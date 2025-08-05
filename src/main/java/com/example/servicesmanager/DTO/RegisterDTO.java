package com.example.servicesmanager.DTO;

import com.example.servicesmanager.Models.UserRole;

public record RegisterDTO(String login, String password, UserRole role) {
    
}
