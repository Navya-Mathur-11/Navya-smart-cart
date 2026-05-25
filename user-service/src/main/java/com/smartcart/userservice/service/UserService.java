package com.smartcart.userservice.service;

import com.smartcart.userservice.dto.UserDTO;

public interface UserService {

    String registerUser(UserDTO userDTO);

    String loginUser(UserDTO userDTO);
}