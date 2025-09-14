package com.backend_nebula.back_nebula.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend_nebula.back_nebula.Entity.Empleado;
import com.backend_nebula.back_nebula.Repository.EmpleadoRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Empleado empleado) {
        if (empleadoRepository.findByCorreoEmpleado(empleado.getCorreoEmpleado()).isPresent()) {
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }

        empleado.setContraseñaEmpleado(passwordEncoder.encode(empleado.getContraseñaEmpleado()));
        empleadoRepository.save(empleado);

        return ResponseEntity.ok("Empleado registrado correctamente");
    }
}
