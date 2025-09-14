package com.backend_nebula.back_nebula.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.backend_nebula.back_nebula.Entity.Empleado;
import com.backend_nebula.back_nebula.Repository.EmpleadoRepository;

public class EmpleadoDetailsService implements UserDetailsService{

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Empleado empleado = empleadoRepository.findByCorreoEmpleado(correo)
            .orElseThrow(() -> new UsernameNotFoundException("Empleado no encontrado"));

        return new User(empleado.getCorreoEmpleado(), empleado.getContraseñaEmpleado(),
            List.of(new SimpleGrantedAuthority("ROLE_" + empleado.getRolEmpleado().name())));
    }
    
}
