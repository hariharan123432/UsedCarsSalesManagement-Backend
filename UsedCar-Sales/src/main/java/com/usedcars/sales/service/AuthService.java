package com.usedcars.sales.service;

import com.usedcars.sales.dto.auth.AuthRequest;
import com.usedcars.sales.dto.auth.AuthResponse;
import com.usedcars.sales.dto.auth.RegisterRequest;
import com.usedcars.sales.dto.auth.UserResponse;
import com.usedcars.sales.entity.User;

public interface AuthService {

    AuthResponse login(AuthRequest request);

    UserResponse register(RegisterRequest request);
    
    User getUserFromToken(String token);
}
