package com.banking.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import com.banking.auth.dto.APIResponse;
import com.banking.auth.dto.LoginDto;
import com.banking.auth.dto.UpdatePasswordDto;
import com.banking.auth.dto.UserDto;
import com.banking.auth.entity.User;
import com.banking.auth.repository.UserRepository;
import com.banking.auth.service.AuthService;
// import com.banking.auth.service.JwtService; // 🔒 Commented JWT

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // @Autowired
    // private JwtService jwtService; // 🔒 Commented JWT

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private UserRepository userRepository;

    // ---------- Register ----------
    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto dto) {
        if (dto.getRole() == null || dto.getRole().isEmpty()) {
            dto.setRole("ROLE_USER");
        }

        APIResponse<String> response = authService.register(dto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    // ---------- Update Password ----------
    @PutMapping("/update-password")
    public ResponseEntity<APIResponse<String>> updatePassword(@RequestBody UpdatePasswordDto updatePasswordDto) {
        APIResponse<String> response = authService.setNewPassword(updatePasswordDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    // ---------- Login (without JWT) ----------
    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto) {
        APIResponse<String> response = new APIResponse<>();
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(loginDto.getUsernameOrEmail(), loginDto.getPassword());


        try {
            Authentication authenticate = authManager.authenticate(token);

            if (authenticate.isAuthenticated()) {
                // 🔒 JWT generation commented out
                // String jwtToken = jwtService.generateToken(
                //         loginDto.getUsername(),
                //         authenticate.getAuthorities().iterator().next().getAuthority()
                // );

                response.setMessage("Login Successful");
                response.setStatus(200);
                response.setData("User logged in successfully (JWT disabled)");
                return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.setMessage("Failed");
        response.setStatus(401);
        response.setData("Unauthorized Access");
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    // ---------- Get User ----------
    @GetMapping("/get-user")
    public ResponseEntity<User> getUser(@RequestParam("username") String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return ResponseEntity.ok(user);
    }

}
