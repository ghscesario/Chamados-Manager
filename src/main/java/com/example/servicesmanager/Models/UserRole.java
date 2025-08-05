package com.example.servicesmanager.Models;

public enum UserRole {
    ADMIN("admin"),
    USER("user");

    @SuppressWarnings("FieldMayBeFinal")
    private String role;

    private UserRole(String role){
      this.role = role;  
    }

    public String getRole(){
        return role;
    }

}
