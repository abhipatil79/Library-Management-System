package com.library.service;

import com.library.dto.ApiResponse;
import com.library.dto.LoginRequest;
import com.library.dto.RegisterRequest;
import java.util.List;
import com.library.entity.User;

public interface UserService {
	ApiResponse registerUser(RegisterRequest request);

    ApiResponse loginUser(LoginRequest request);

    ApiResponse logoutUser();
    
    List<User> getAllUsers();
    
}
