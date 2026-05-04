package ru.poteha.rent.user.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UserDetails;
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

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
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
    public UserDetails loadByUsername(String name) {
        return userRepository.findByUsername(name).orElseThrow(() -> new UsernameNotFoundException(name));
    }

    @Override
    public void userUpdate(UUID userId, UserUpdate request) {

        var result = userRepository.update((rt, cu, cb) -> {

                if (request.getFirstname() != null && !request.getFirstname().isBlank()) {
                    cu.set(rt.get(User_.FIRST_NAME), request.getFirstname());
                }

            cu.set(rt.get(User_.MODIFIED), LocalDateTime.now());

            return cb.and(cb.equal(rt.get(User_.ID), userId));
        });

        if (result != 1) throw new UserException.NotFound();
    }

    @Override
    public void changePassword(UUID userId, ChangePassword model) {
        var result = userRepository.update((rt, cu, cb) -> {
            cu.set(rt.get(User_.PASSWORD), model.getNewPassword());
            cu.set(rt.get(User_.MODIFIED), LocalDateTime.now());
            return cb.equal(rt.get(User_.ID), userId);
        });

        if (result != 1) throw new UserException.NotFound();
    }

    @Override
    public void becomeOwner(UUID userId, BecomeOwner model) {
        userRepository.update((rt, cu, cb) -> {
            cu.set(rt.get(User_.AUTHORITIES), List.of(Role.OWNER, Role.RENTER));
            cu.set(rt.get(User_.MODIFIED), LocalDateTime.now());
            return cb.equal(rt.get(User_.ID), userId);
        });
    }

    @Override
    public void addFailedPasswordAttempt(String username) {
        userRepository.update((rt, cu, cb) -> {
            cu.set(rt.get(User_.failedPwdAttempts),
                    cb.sum(cb.coalesce(rt.get(User_.FAILED_PWD_ATTEMPTS), cb.literal(0)), cb.literal(1)));
            cu.set(rt.get(User_.MODIFIED), LocalDateTime.now());
            return cb.and(
                    cb.equal(rt.get(User_.USERNAME), username),
                    cb.or(
                            cb.isNull(rt.get(User_.FAILED_PWD_ATTEMPTS)),
                            cb.lessThan(rt.get(User_.FAILED_PWD_ATTEMPTS), 3)
                    )
            );
        });
    }

    @Override
    public void deleteUser(UUID userId, boolean isAuth) {
        userRepository.findById(userId).ifPresentOrElse(userRepository::delete, () -> {
            throw new UserException.NotFound();
        });
    }
}