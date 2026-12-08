package com.resuelveya.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Categoria extends Identifiable {

    @Column(length=80, unique=true)
    @Required
    String nombre;

    @TextArea
    @Column(length=255)
    String descripcion;
}
