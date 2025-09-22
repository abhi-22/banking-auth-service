package com.banking.auth.service;

import com.banking.auth.dto.UserDto;
import com.banking.auth.dto.UpdatePasswordDto;
import com.banking.auth.entity.User;
import com.banking.auth.entity.UserDetails;
import com.banking.auth.repository.UserRepository;
import com.banking.auth.dto.APIResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ---------- Register User ----------
    public APIResponse<String> register(UserDto dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            return buildResponse("Registration Failed", 500, "User with username exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            return buildResponse("Registration Failed", 500, "User with Email Id exists");
        }

        // Convert DTO -> Entity
        User user = new User();
        user.setName(dto.getName());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        if (dto.getUserDetails() != null) {
            UserDetails userDetails = new UserDetails();
            userDetails.setPhoneNum(dto.getUserDetails().getPhoneNum());
            userDetails.setAddress(dto.getUserDetails().getAddress());
            user.setUserDetails(userDetails);
        }

        userRepository.save(user);

        return buildResponse("Registration Done", 201, "User is registered");
    }

    // ---------- Update Password ----------
    public APIResponse<String> setNewPassword(UpdatePasswordDto updatePasswordDto) {

        User user = userRepository.findByEmail(updatePasswordDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + updatePasswordDto.getEmail()));

        // Check old password with PasswordEncoder
        if (passwordEncoder.matches(updatePasswordDto.getOldPassword(), user.getPassword())) {
            user.setPassword(passwordEncoder.encode(updatePasswordDto.getNewPassword()));
            userRepository.save(user);
            return buildResponse("Done", 200, "User password is updated");
        }

        return buildResponse("Failed", 400, "Old password is incorrect");
    }

    // ---------- Helper method ----------
    private APIResponse<String> buildResponse(String message, int status, String data) {
        APIResponse<String> response = new APIResponse<>();
        response.setMessage(message);
        response.setStatus(status);
        response.setData(data);
        return response;
    }
}
