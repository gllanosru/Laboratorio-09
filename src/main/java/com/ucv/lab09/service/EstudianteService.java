package com.ucv.lab09.service;

import com.ucv.lab09.model.Estudiante;
import javafx.scene.control.TextArea;

public class EstudianteService implements IEstudianteService{

    @Override
    public double validarPromedio(String notaTexto) {
        try {
            double promedio = Double.parseDouble(notaTexto);
            if (promedio < 0 || promedio > 20) return -1;
            return promedio;
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
    @Override
    public void listarEstudiante(Estudiante e, TextArea txtArea) {
        txtArea.appendText(e.MostrarInfo());
    }
}
