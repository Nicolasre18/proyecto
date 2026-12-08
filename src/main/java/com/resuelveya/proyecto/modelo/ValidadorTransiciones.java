package com.resuelveya.proyecto.modelo;

public class ValidadorTransiciones {

    public boolean esPermitida(Estado actual, Estado nuevo) {
        if (actual == null || nuevo == null) return false;
        return switch (actual) {
            case NUEVO -> nuevo == Estado.ASIGNADO;
            case ASIGNADO -> nuevo == Estado.EN_ATENCION;
            case EN_ATENCION -> nuevo == Estado.RESUELTO;
            case RESUELTO -> nuevo == Estado.CERRADO || nuevo == Estado.EN_ATENCION;
            case CERRADO -> false;
        };
    }

    public void validarNoCerrado(Estado estado) {
        if (Estado.CERRADO.equals(estado)) {
            throw new IllegalStateException("No se permiten cambios en un ticket cerrado");
        }
    }
}
