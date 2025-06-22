package ru.poteha.rent.context.web;

import org.springframework.security.core.annotation.CurrentSecurityContext;

import java.lang.annotation.*;

@Target({ ElementType.PARAMETER, ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@CurrentSecurityContext(expression = "authentication")
public @interface CurrentAuth {
}
