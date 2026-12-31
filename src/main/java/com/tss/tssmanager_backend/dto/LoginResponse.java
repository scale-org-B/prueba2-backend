package com.tss.tssmanager_backend.dto;

import lombok.Data;
import java.util.Map;

@Data
public class LoginResponse {
    private String token;
    private String message;
    private String rol;
    private Map<String, Boolean> modulosActivos;

    public LoginResponse(String token, String message, String rol, Map<String, Boolean> modulosActivos) {
        this.token = token;
        this.message = message;
        this.rol = rol;
        this.modulosActivos = modulosActivos;
    }
}