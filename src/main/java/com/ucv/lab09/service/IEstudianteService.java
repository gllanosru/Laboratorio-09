package com.ucv.lab09.service;
import com.ucv.lab09.model.Estudiante;
import javafx.scene.control.TextArea;

public interface IEstudianteService {
    double validarPromedio(String notaTexto);
    void listarEstudiante(Estudiante e, TextArea txtArea);
}
