package ru.poteha.rent.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.*;
import ru.poteha.rent.user.model.UserModify.*;

import java.util.UUID;

public interface UserService {

    Page<UserShort> searchBy(UserSearch search, UUID userId, Pageable page);

    UserDetail getById(UUID id);

    void changePassword(UUID userId, ChangePassword model);

    void becomeOwner(UUID userId, BecomeOwner model);

    void addFailedPasswordAttempt(String username);

    void deleteUser(UUID userId, boolean isAuth);

    void createVerify(UserCreate model);

    void create(UserCreate model);

    //
    // Методы исключения, используется в контексте аутентификации
    //
    User importOAuth2(OAuth2User oAuth2User);

    UserDetails loadByUsername(String name);

    void userUpdate(UUID userId, UserUpdate request);
}
