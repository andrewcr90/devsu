package com.devsu.banco.clientes.infraestructure.security;

import com.devsu.banco.clientes.application.port.out.PasswordHasherPort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordHasher implements PasswordHasherPort {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String hash(String contrasena) {

        return encoder.encode(contrasena);
    }

    @Override
    public boolean coincide(String contrasena, String hash) {
        return encoder.matches(contrasena, hash);
    }

}