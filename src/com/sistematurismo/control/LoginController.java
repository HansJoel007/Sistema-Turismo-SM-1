// src/com/sistematurismo/control/LoginController.java
package com.sistematurismo.control;

import com.sistematurismo.modelo.Usuario;
import com.sistematurismo.servicio.AuthService;

public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    public Usuario iniciarSesion(String username, String password) throws Exception {
        return authService.login(username, password);
    }
}
