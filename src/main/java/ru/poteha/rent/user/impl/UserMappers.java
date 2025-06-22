package ru.poteha.rent.user.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;
import ru.poteha.rent.user.UserMapper;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.Role;
import ru.poteha.rent.user.model.UserDetail;
import ru.poteha.rent.user.model.UserShort;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
class UserMappers implements UserMapper {

    void update(User user, OAuth2User oAuth2User, boolean enabled) {
        user.setUsername(oAuth2User.getName());
        if (user.getAuthorities() == null) {
            user.setAuthorities(List.of(Role.RENTER));
        }
        if (user.isEnabled() == enabled) {
            user.setEnabled(enabled);
        }
    }

    @Override
    public UserShort toShort(User user) {
        var userShort = new UserShort();
        userShort.setFirstName(user.getFirstName());
        userShort.setId(user.getId());
        return userShort;
    }

    @Override
    public UserDetail toDetail(User user) {
        var detail = new UserDetail();
        detail.setUsername(user.getUsername());
        detail.setId(user.getId());
        detail.setRoles(user.getAuthorities());
        return detail;
    }
}
