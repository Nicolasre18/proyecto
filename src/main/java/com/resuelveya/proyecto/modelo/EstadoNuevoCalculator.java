package com.resuelveya.proyecto.modelo;

import org.openxava.calculators.ICalculator;

public class EstadoNuevoCalculator implements ICalculator {

    @Override
    public Object calculate() throws Exception {
        return Estado.NUEVO;
    }
}
