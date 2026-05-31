package com.financetracker.finance_tracker.service;

import org.springframework.stereotype.Service;
import com.financetracker.finance_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

}