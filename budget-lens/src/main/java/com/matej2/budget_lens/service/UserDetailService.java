package com.matej2.budget_lens.service;

import com.matej2.budget_lens.model.entity.User;
import com.matej2.budget_lens.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserDetailService {
    private final UserRepository userRepository;
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    @Transactional
    public void addUser(User user) {
        userRepository.save(user);
    }
    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User getCurrentUser() {
        org.springframework.security.core.userdetails.User userSecurityContext = (org.springframework.security.core.userdetails.User) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        return this.userRepository.findByEmail(Objects.requireNonNull(userSecurityContext).getUsername()).orElseThrow();
    }
}
