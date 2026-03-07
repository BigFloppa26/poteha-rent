package ru.poteha.rent.auth.portable.rest;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.poteha.rent.auth.AuthRepository;
import ru.poteha.rent.auth.impl.jpa.Auth;
import ru.poteha.rent.confirm.ConfirmService;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
public class TokenRefreshTest {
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
    void successfulTokenRefresh() throws Exception {
        defaultAuthRepositoryFindById(authRepository, true);
        defaultAuthRepositorySave(authRepository);

        mockMvc.perform(put("/token/refresh")
                .header("User-Agent", "Windows 11")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\": \"4e55a5e3-beda-4210-a0f9-85097e5e6069\"}")
        ).andExpectAll(
                status().is2xxSuccessful(),
                jsonPath("$.accessToken").exists(),
                jsonPath("$.tokenType").value("Bearer")
        );
    }

    private static void defaultAuthRepositoryFindById(AuthRepository mock, boolean userEnabled) {
        Mockito.when(mock.findById(Mockito.any(UUID.class))).thenAnswer(it -> {
            var auth = new Auth();
            auth.setUserAgent("Windows 11");
            auth.setId(it.getArgument(0, UUID.class));
            var user = new User();
            user.setAuthorities(List.of(Role.RENTER));
            user.setId(UUID.randomUUID());
            user.setEnabled(userEnabled);
            auth.setUser(user);
            return Optional.of(auth);
        });
    }


    private static void defaultAuthRepositorySave(AuthRepository mock) {

    }
}
