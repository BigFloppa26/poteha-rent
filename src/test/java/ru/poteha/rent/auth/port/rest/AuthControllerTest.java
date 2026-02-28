package ru.poteha.rent.auth.port.rest;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import ru.poteha.rent.auth.AuthRepository;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.auth.portable.rest.AuthController;
import ru.poteha.rent.confirm.ConfirmRepository;
import ru.poteha.rent.confirm.impl.jpa.Confirm;
import ru.poteha.rent.confirm.model.ConfirmFactory;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.itemstatic.feature.FeatureToggle;
import ru.poteha.rent.notification.NotificationService;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.Role;
import ru.poteha.rent.user.model.UserFactory;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import static org.mockito.ArgumentMatchers.anyString;

@Slf4j
@WebMvcTest(
        controllers = {
                AuthController.class
        },
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.auth.*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.confirm.*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.context.web.*")
        },
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.context.web.stdconverter.*")
        }
)
public class AuthControllerTest {

    @MockitoBean
    protected NotificationService notificationService;

    @MockitoBean
    protected ConfirmRepository confirmRepository;

    @MockitoBean
    protected AuthRepository authRepository;

    @MockitoBean
    protected EntityManager entityManager;

    @MockitoBean
    protected FeatureToggle featureToggle;

    @MockitoBean
    protected UserService userService;

    //
    //
    //

    @Autowired
    protected JsonMapper jsonMapper;

    @Autowired
    protected MockMvc mockMvc;

    @Test
    @DisplayName("Форма входа. Неверный пароль")
    void incorrectPassword() throws Exception {
        BDDMockito.given(userService.loadByUsername(anyString())).willAnswer(i -> {
            var user = new User();
            user.setUsername(i.getArgument(0, String.class));
            user.setAuthorities(List.of(Role.RENTER));
            user.setPassword("{noop}password!2");
            user.setId(UUID.randomUUID());
            user.setEnabled(false);
            return user;
        });

        mockMvc.perform(
                MockMvcRequestBuilders.post("/login")
                        .formField("username", "renter@poteha.ru")
                        .formField("password", "password")
        ).andExpectAll(
                MockMvcResultMatchers.status().is4xxClientError(),
                MockMvcResultMatchers.jsonPath("$.detail").value("User is disabled")
        );
    }

    @Test
    @DisplayName("Форма входа. Пользователь отключен")
    void disabledUser() throws Exception {
        BDDMockito.given(userService.loadByUsername(BDDMockito.anyString()))
                .willAnswer(i -> UserFactory.supply(u -> {
                    u.setUsername(i.getArgument(0, String.class));
                    u.setAuthorities(List.of(Role.RENTER));
                    u.setEnabled(false);
                }));

        mockMvc.perform(
                MockMvcRequestBuilders.post("/login")
                        .formField("username", "renter@poteha.ru")
                        .formField("password", "password!2")
        ).andExpect(
                MockMvcResultMatchers.status().is4xxClientError()
        );
    }

    @Test
    @DisplayName("Форма входа. Выключена 2FA")
    void login() throws Exception {
        var userRef = new AtomicReference<>(new User());
        BDDMockito.given(userService.loadByUsername(BDDMockito.anyString()))
                .willAnswer(i -> UserFactory.supply(userRef, u -> {
                    u.setUsername(i.getArgument(0, String.class));
                    u.setAuthorities(List.of(Role.RENTER));
                    u.setEnabled(true);
                }));

        var confirmRef = new AtomicReference<Confirm>();
        BDDMockito.given(confirmRepository.saveAndFlush(BDDMockito.any()))
                .willAnswer(i -> ConfirmFactory.supply(confirmRef, i.getArgument(0, Confirm.class), c -> {
                    c.setId(UUID.randomUUID());
                }));

        var mvcResult = mockMvc.perform(
                MockMvcRequestBuilders.post("/login")
                        .formField("username", "renter@poteha.ru")
                        .formField("password", "password!2")
        ).andExpectAll(
                MockMvcResultMatchers.status().is2xxSuccessful(),
                MockMvcResultMatchers.jsonPath("$.id").exists()
        ).andReturn();

        var confirmShort = jsonMapper.readValue(mvcResult.getResponse().getContentAsString(), ConfirmShort.class);

        //
        //
        //
        BDDMockito.given(confirmRepository.findById(confirmRef.get().getId()))
                .willReturn(Optional.of(confirmRef.get()));
        BDDMockito.given(entityManager.find(BDDMockito.any(), BDDMockito.any(UUID.class)))
                .willReturn(userRef.get());
        BDDMockito.given(authRepository.save(BDDMockito.any())).willAnswer(invocation -> {
            var auth = invocation.getArgument(0, Auth.class);
            auth.setId(UUID.randomUUID());
            return auth;
        });

        mockMvc.perform(
                MockMvcRequestBuilders.get(confirmShort.getUrl() + "?confirmId=" + confirmShort.getId())
        ).andExpect(
                MockMvcResultMatchers.status().is2xxSuccessful()
        );
    }
}
