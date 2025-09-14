package com.backend_nebula.back_nebula.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleados")
public class Empleado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreEmpleado;
    private String apellidoMaternoEmpleado;
    private String apellidoPaternoEmpleado;
    private int edadEmpleado;

    @Enumerated(EnumType.STRING)
    private RolEmpleado rolEmpleado;

    @Column(unique = true)
    private String correoEmpleado;

    private String telefonoEmpleado;
    private String contraseñaEmpleado;

    public Empleado(){}

    public Empleado(Long id, String nombreEmpleado, String apellidoMaternoEmpleado, String apellidoPaternoEmpleado,
            int edadEmpleado, RolEmpleado rolEmpleado, String correoEmpleado, String telefonoEmpleado,
            String contraseñaEmpleado) {
        this.id = id;
        this.nombreEmpleado = nombreEmpleado;
        this.apellidoMaternoEmpleado = apellidoMaternoEmpleado;
        this.apellidoPaternoEmpleado = apellidoPaternoEmpleado;
        this.edadEmpleado = edadEmpleado;
        this.rolEmpleado = rolEmpleado;
        this.correoEmpleado = correoEmpleado;
        this.telefonoEmpleado = telefonoEmpleado;
        this.contraseñaEmpleado = contraseñaEmpleado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getApellidoMaternoEmpleado() {
        return apellidoMaternoEmpleado;
    }

    public void setApellidoMaternoEmpleado(String apellidoMaternoEmpleado) {
        this.apellidoMaternoEmpleado = apellidoMaternoEmpleado;
    }

    public String getApellidoPaternoEmpleado() {
        return apellidoPaternoEmpleado;
    }

    public void setApellidoPaternoEmpleado(String apellidoPaternoEmpleado) {
        this.apellidoPaternoEmpleado = apellidoPaternoEmpleado;
    }

    public int getEdadEmpleado() {
        return edadEmpleado;
    }

    public void setEdadEmpleado(int edadEmpleado) {
        this.edadEmpleado = edadEmpleado;
    }

    public RolEmpleado getRolEmpleado() {
        return rolEmpleado;
    }

    public void setRolEmpleado(RolEmpleado rolEmpleado) {
        this.rolEmpleado = rolEmpleado;
    }

    public String getCorreoEmpleado() {
        return correoEmpleado;
    }

    public void setCorreoEmpleado(String correoEmpleado) {
        this.correoEmpleado = correoEmpleado;
    }

    public String getTelefonoEmpleado() {
        return telefonoEmpleado;
    }

    public void setTelefonoEmpleado(String telefonoEmpleado) {
        this.telefonoEmpleado = telefonoEmpleado;
    }

    public String getContraseñaEmpleado() {
        return contraseñaEmpleado;
    }

    public void setContraseñaEmpleado(String contraseñaEmpleado) {
        this.contraseñaEmpleado = contraseñaEmpleado;
    }

    @Override
    public String toString() {
        return "Empleado [id=" + id + ", nombreEmpleado=" + nombreEmpleado + ", apellidoMaternoEmpleado="
                + apellidoMaternoEmpleado + ", apellidoPaternoEmpleado=" + apellidoPaternoEmpleado + ", edadEmpleado="
                + edadEmpleado + ", rolEmpleado=" + rolEmpleado + ", correoEmpleado=" + correoEmpleado
                + ", telefonoEmpleado=" + telefonoEmpleado + ", contraseñaEmpleado=" + contraseñaEmpleado + "]";
    }

    
}
