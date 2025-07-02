package ru.poteha.rent.user.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserModify {

    @Setter
    @Getter
    public static class ChangePassword {
        @NotBlank
        private String oldPassword;
        @NotBlank
        private String newPassword;
    }

}
