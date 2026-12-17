package com.matej2.budget_lens.utils;

import com.matej2.budget_lens.model.entity.User;

public class SecurityUtils {
    public static User toRegisteredUser(org.springframework.security.core.userdetails.User user) {
        User registeredUser = new User();
        registeredUser.setEmail(user.getUsername());
        return registeredUser;
    }
}
