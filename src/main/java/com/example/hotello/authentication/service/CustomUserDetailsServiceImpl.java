package com.example.hotello.authentication.service;

import com.example.hotello.authentication.entity.AppUser;
import com.example.hotello.authentication.repository.AppUserRepository;
import com.example.hotello.common.exception.UsernameNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    @Override
    public AppUser loadUserByUsername(String username) throws UsernameNotFoundException {
        return appUserRepository.findByUsername(username).orElseThrow(UsernameNotFoundException::new);
    }
}
