package com.matej2.budget_lens.utils;

import com.matej2.budget_lens.model.entity.User;

import java.security.Principal;
import java.util.Objects;

public class SecurityUtils {

    public static User toRegisteredUser(Principal principal) {
        User registeredUser = new User();
        org.springframework.security.core.userdetails.User userDetails = (org.springframework.security.core.userdetails.User) Objects.requireNonNull(principal);
        registeredUser.setEmail(userDetails.getUsername());
        return registeredUser;
    }
}
