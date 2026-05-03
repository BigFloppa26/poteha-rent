package ru.poteha.rent.user.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;
import ru.poteha.rent.context.client.minio.MinioPresignedUrlGenerator;
import ru.poteha.rent.user.UserMapper;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.*;
import ru.poteha.rent.user.model.UserModify.*;

import java.net.URI;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
class UserMappers implements UserMapper {

    @Value("${spring.image.backet-name}")
    private String BACKET_NAME;

    private final MinioPresignedUrlGenerator generator;

    User fromCreate(UserCreate userCreate) {
        var user = new User();
        user.setAuthorities(List.of(Role.RENTER));
        user.setPassword("{noop}" + userCreate.getPassword());
        user.setUsername(userCreate.getEmail());
        user.setEnabled(true);
        return user;
    }

    void update(User user, OAuth2User oAuth2User, boolean enabled) {
        user.setUsername(oAuth2User.getName());
        if (user.getAuthorities() == null) {
            user.setAuthorities(List.of(Role.RENTER));
            user.setEnabled(enabled);
        }
    }

    @Override
    public UserShort toShort(User user) {
        var target = new UserShort();

        target.setUserPhoto(
                user.getPhoto() != null && !user.getPhoto().isBlank()
                        ? URI.create(generator.generatePresignedUrl(BACKET_NAME, user.getPhoto()))
                        : null
        );
        target.setFirstName(user.getFirstName());
        target.setUsername(user.getUsername());
        target.setId(user.getId());

        return target;
    }

    @Override
    public UserDetail toDetail(User user) {
        var detail = new UserDetail();
        detail.setUsername(user.getUsername());
        detail.setId(user.getId());
        detail.setRoles(user.getAuthorities());
        detail.setPhoto(
                URI.create(
                        generator.generatePresignedUrl(user.getId() + "-photo-profile.jpeg", user.getPhoto())));
        return detail;
    }
}
