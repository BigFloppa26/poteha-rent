package ru.poteha.rent.user.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.poteha.rent.user.UserRepository;
import ru.poteha.rent.user.UserService;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.impl.jpa.User_;
import ru.poteha.rent.user.model.*;
import ru.poteha.rent.user.model.UserModify.*;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {
    private final UserRepository userRepository;
    private final UserMappers userMapper;

    @Override
    public void createVerify(UserCreate model) {
        if (userRepository.existsByUsername(model.getEmail()))
            throw new UserException.AlreadyExists();
    }

    @Override
    @Transactional
    public void create(UserCreate model) {
        createVerify(model);
        userRepository.save(userMapper.fromCreate(model));
    }

    @Override
    public Page<UserShort> searchBy(UserSearch search, UUID userId, Pageable page) {
        return userRepository.findBy(Specification.allOf(
                (r, cq, cb) -> StringUtils.hasText(search.getFirstName())
                        ? cb.like(cb.lower(r.get(User_.FIRST_NAME)), '%' + search.getFirstName().toLowerCase() + '%')
                        : null
        ), query -> query.page(page).map(userMapper::toShort));
    }

    @Override
    public UserDetail getById(UUID id) {
        return userRepository.findById(id).map(userMapper::toDetail).orElseThrow(UserException.NotFound::new);
    }

    @Override
    @Transactional
    public User importOAuth2(OAuth2User oAuth2User) {
        var user = userRepository.findByUsername(oAuth2User.getName()).orElseGet(User::new);
        userMapper.update(user, oAuth2User, true);
        return userRepository.saveAndFlush(user);
    }

    @Override
    @Transactional
    public void changePassword(UUID userId, ChangePassword model) {
        var user = userRepository.findById(userId).orElseThrow(UserException.NotFound::new);
        user.setPassword(model.getNewPassword());
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void becomeOwner(UUID userId, BecomeOwner model) {
        var user = userRepository.findById(userId).orElseThrow(UserException.NotFound::new);
        userMapper.update(user, model);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void addFailedPasswordAttempt(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            userMapper.updateByFailedPasswordAttempts(user, 1, it -> it < 3);
            userRepository.save(user);
        });
    }

    @Override
    public void deleteUser(UUID userId, boolean isAuth) {
        userRepository.findById(userId).ifPresentOrElse(userRepository::delete, () -> {
            throw new UserException.NotFound();
        });
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
