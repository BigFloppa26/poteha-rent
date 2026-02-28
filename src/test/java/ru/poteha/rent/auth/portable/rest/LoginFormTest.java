package ru.poteha.rent.auth.portable.rest;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.poteha.rent.auth.AuthRepository;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.auth.model.AuthCreate;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.confirm.model.ConfirmCreate;
import ru.poteha.rent.confirm.model.ConfirmCypher;
import ru.poteha.rent.confirm.model.ConfirmShort;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@WebMvcTest(
        controllers = {
                AuthController.class
        },
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.auth.*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.context.web.*")
        },
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "ru.poteha.rent.context.web.stdconverter.*")
        }
)
public class LoginFormTest {

    @MockitoBean
    protected AuthRepository authRepository;
    @MockitoBean
    protected ConfirmService confirmService;
    @MockitoBean
    protected EntityManager entityManager;
    @MockitoBean
    protected UserService userService;

    @Autowired
    protected MockMvc mockMvc;

    @Test
    void successfulLoginWith2faDisabled() throws Exception {
        defaultUserServiceLoadByUsername(userService, true, false);
        defaultConfirmServiceGenerateAndSend(confirmService);
        defaultConfirmServiceGetPayload(confirmService);
        defaultEntityManagerFind(entityManager, true);
        defaultAuthRepositorySave(authRepository);

        mockMvc.perform(post("/login")
                .formField("username", "user@user.ru")
                .formField("password", "password!2")
        ).andExpectAll(
                status().is2xxSuccessful(),
                jsonPath("$.id").exists(),
                jsonPath("$.confirmed").value("true")
        );

        mockMvc.perform(get("/auth/token")
                .queryParam("confirmId", UUID.randomUUID().toString())
        ).andExpectAll(
                status().is2xxSuccessful(),
                jsonPath("$.accessToken").exists(),
                jsonPath("$.tokenType").value("Bearer")
        );
    }

    @Test
    void unsuccessfulLoginWithIncorrectPassword() throws Exception {
        defaultUserServiceLoadByUsername(userService, true, false);

        mockMvc.perform(post("/login")
                .formField("username", "user@user.ru")
                .formField("password", "incorrect")
        ).andExpectAll(
                status().is4xxClientError()
        );
    }

    @Test
    void unsuccessfulLoginByDisabledUser() throws Exception {
        defaultUserServiceLoadByUsername(userService, false, true);

        mockMvc.perform(post("/login")
                .formField("username", "user@user.ru")
                .formField("password", "password!2")
        ).andExpectAll(
                status().is4xxClientError()
        );
    }

    @Test
    void unsuccessfulLoginByUnknownUser() throws Exception {
        mockMvc.perform(post("/login")
                .formField("username", "unknown")
                .formField("password", "password!2")
        ).andExpectAll(
                status().is4xxClientError()
        );
    }

    private static void defaultUserServiceLoadByUsername(UserService mock, boolean enabled, boolean confirmAuth) {
        Mockito.when(mock.loadByUsername(Mockito.anyString())).thenAnswer(it -> {
            var user = new User();
            user.setUsername(it.getArgument(0, String.class));
            user.setAuthorities(List.of(Role.RENTER));
            user.setPassword("{noop}password!2");
            user.setConfirmAuth(confirmAuth);
            user.setId(UUID.randomUUID());
            user.setEnabled(enabled);
            return user;
        });
    }

    private static void defaultConfirmServiceGenerateAndSend(ConfirmService mock) {
        Mockito.when(mock.generateAndSend(Mockito.anyBoolean(), Mockito.any())).thenAnswer(it -> {
            var feature = it.getArgument(0, Boolean.class);
            var create = (ConfirmCreate) it.getArgument(1, Supplier.class).get();

            var confirmShort = new ConfirmShort();
            confirmShort.setId(UUID.randomUUID());
            confirmShort.setUrl(create.getUrl());
            confirmShort.setConfirmed(!feature);
            return confirmShort;
        });
    }

    private static void defaultConfirmServiceGetPayload(ConfirmService mock) {
        Mockito.when(mock.getPayload(Mockito.any(ConfirmCypher.class), Mockito.any())).thenAnswer(it -> {
            var authCreate = new AuthCreate();
            authCreate.setUserId(UUID.randomUUID());
            authCreate.setUserAgent("Windows 11");
            return authCreate;
        });
    }

    private static void defaultEntityManagerFind(EntityManager mock, boolean enabled) {
        Mockito.when(mock.find(Mockito.any(), Mockito.any())).thenAnswer(it -> {
            var user = new User();
            user.setAuthorities(List.of(Role.RENTER));
            user.setId(UUID.randomUUID());
            user.setEnabled(enabled);
            return user;
        });
    }

    private static void defaultAuthRepositorySave(AuthRepository mock) {
        Mockito.when(mock.save(Mockito.any(Auth.class))).thenAnswer(it -> {
            var auth = it.getArgument(0, Auth.class);
            auth.setId(UUID.randomUUID());
            return auth;
        });
    }

}
