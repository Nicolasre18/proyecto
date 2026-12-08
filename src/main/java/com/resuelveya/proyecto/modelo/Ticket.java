package com.resuelveya.proyecto.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.ListProperties;
import org.openxava.annotations.Required;
import org.openxava.annotations.TextArea;
import org.openxava.model.Identifiable;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Ticket extends Identifiable {

    @Column(length=20, unique=true)
    @Required
    String numero;

    @Column(length=150)
    @Required
    String titulo;

    @TextArea
    @Column(length=2000)
    @Required
    String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(length=10)
    @Required
    Prioridad prioridad;

    @Enumerated(EnumType.STRING)
    @Column(length=20)
    @Required
    @DefaultValueCalculator(EstadoNuevoCalculator.class)
    Estado estado;

    LocalDateTime fechaCreacion;

    LocalDateTime fechaResolucion;

    LocalDateTime fechaCierre;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="solicitante_id")
    @DescriptionsList
    Persona solicitante;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="responsable_id")
    @DescriptionsList
    Persona responsable;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="categoria_id")
    @DescriptionsList
    Categoria categoria;

    @ElementCollection(fetch=FetchType.LAZY)
    @CollectionTable(name="comentario", joinColumns=@JoinColumn(name="ticket_id"))
    @ListProperties("texto, fecha, autor")
    Collection<Comentario> comentarios = new ArrayList<>();

    public void agregarComentario(Persona autor, String texto) {
        if (Estado.CERRADO.equals(estado)) {
            throw new IllegalStateException("No se pueden agregar comentarios a un ticket cerrado");
        }
        Comentario comentario = new Comentario();
        comentario.setAutor(autor);
        comentario.setTexto(texto);
        comentario.setFecha(LocalDateTime.now());
        comentarios.add(comentario);
    }
}
