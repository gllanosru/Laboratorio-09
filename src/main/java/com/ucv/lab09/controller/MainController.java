package com.ucv.lab09.controller;

import com.ucv.lab09.model.EstudiantePostgrado;
import com.ucv.lab09.model.EstudiantePregrado;
import com.ucv.lab09.service.EstudianteService;
import com.ucv.lab09.service.IEstudianteService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

    public class MainController {

        private final IEstudianteService estudianteService = new EstudianteService();

        // --- Componentes Tab Pregrado ---
        @FXML private TextField txtApellidosPre;
        @FXML private TextField txtNombresPre;
        @FXML private ComboBox<String> cbxSemestrePre;
        @FXML private ComboBox<String> cbxCategoriaPre;
        @FXML private ComboBox<String> cbxColegioPre;
        @FXML private TextField txtPromedioPre;
        @FXML private TextArea txaDatosPregrado;

        // --- Componentes Tab Postgrado ---
        @FXML private TextField txtApellidosPos;
        @FXML private TextField txtNombresPos;
        @FXML private ComboBox<String> cbxSemestrePos;
        @FXML private ComboBox<String> cbxGradoPos;
        @FXML private TextArea txaDatosPostgrado;

        @FXML
        public void initialize() {
            // Inicialización de opciones de ComboBoxes si no se configuran en Scene Builder
            if (cbxSemestrePre != null) {
                cbxSemestrePre.getItems().addAll("2010-I", "2011-II");
                cbxCategoriaPre.getItems().addAll("A", "B");
                cbxColegioPre.getItems().addAll("Estatal", "Particular");
            }
            if (cbxSemestrePos != null) {
                cbxSemestrePos.getItems().addAll("2010-I", "2011-II");
                cbxGradoPos.getItems().addAll("Bachiller", "Titulado");
            }
        }

        @FXML
        private void jbtnCrearPregradoActionPerformed(ActionEvent event) {
            String ape = txtApellidosPre.getText();
            String nom = txtNombresPre.getText();
            String sem = cbxSemestrePre.getValue();
            String cat = cbxCategoriaPre.getValue();
            String col = cbxColegioPre.getValue();

            double prom = estudianteService.validarPromedio(txtPromedioPre.getText());

            if (prom == -1) {
                mostrarMensajeError("Error de validación", "Ingrese un Promedio Ponderado numérico válido (0-20).");
            } else {
                EstudiantePregrado estPre = new EstudiantePregrado(ape, nom, sem, cat, prom, col);
                estudianteService.listarEstudiante(estPre, txaDatosPregrado);
            }
        }

        @FXML
        private void jbtnCrearPostgradoActionPerformed(ActionEvent event) {
            String ape = txtApellidosPos.getText();
            String nom = txtNombresPos.getText();
            String sem = cbxSemestrePos.getValue();
            String grado = cbxGradoPos.getValue();

            EstudiantePostgrado estPos = new EstudiantePostgrado(ape, nom, sem, grado);
            estudianteService.listarEstudiante(estPos, txaDatosPostgrado);
        }

        private void mostrarMensajeError(String titulo, String contenido) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(titulo);
            alert.setHeaderText(null);
            alert.setContentText(contenido);
            alert.showAndWait();
        }

}
