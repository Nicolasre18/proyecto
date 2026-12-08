package com.resuelveya.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;

import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.Password;
import org.openxava.annotations.Required;
import org.openxava.calculators.TrueCalculator;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Persona extends Identifiable {

    @Column(length=100)
    @Required
    String nombre;

    @Column(length=120, unique=true)
    @Required
    @Email
    String correo;

    @Column(length=40, unique=true)
    @Required
    String usuario;

    @Column(length=255)
    @Required
    @Password
    String contrasenaHash;

    @Enumerated(EnumType.STRING)
    @Column(length=25)
    @Required
    Rol rol;

    @DefaultValueCalculator(TrueCalculator.class)
    boolean activo;
}
