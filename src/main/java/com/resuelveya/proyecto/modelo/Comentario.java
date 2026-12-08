package com.resuelveya.proyecto.modelo;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;

import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter @Setter
public class Comentario {

    @TextArea
    @Column(length=1000)
    @Required
    String texto;

    @Column
    LocalDateTime fecha;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="autor_id")
    Persona autor;
}
