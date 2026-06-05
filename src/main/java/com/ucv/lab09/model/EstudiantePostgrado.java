package com.ucv.lab09.model;

public class EstudiantePostgrado extends Estudiante {

    private String gradoAcademico;

    //contador con atributo estático
    private static int contadorPos = 0;

    public EstudiantePostgrado(String nombre, String apellido,
                               String semestreIngreso, String gradoAcademico) {
        super(nombre, apellido, semestreIngreso);
        this.gradoAcademico = gradoAcademico;

        //Autorogenerar código
        this.setCodigo(generarCodigoPostgrado());
    }

    //METODOS GETTERS Y SETTERS
    public String getGradoAcademico() {
        return gradoAcademico;
    }

    public void setGradoAcademico(String gradoAcademico) {
        this.gradoAcademico = gradoAcademico;
    }


    private String generarCodigoPostgrado() {
        contadorPos++;
        return String.format("EPOS%04d", contadorPos);
    }

    @Override
    public double pagoParcialPension() { //Creamos un if / if else para ver si cumple con una de las 2 grados academicos de lo contrario nos devuelve 0.0.
        if (gradoAcademico.equalsIgnoreCase("Bachiller")) {
            return 400.0;
        } else if(gradoAcademico.equalsIgnoreCase("Titulado")) {
            return 350.0;
        }
        return 0.0;
    }

    @Override
    public double descuentos(){
        return 0.0;
    }

    @Override
    public String MostrarInfo(){
        return "ESTUDIANTE DE POSTGRADO:" + super.MostrarInfo()+
                "\nGrado Académico\t" + gradoAcademico + "\n";
    }

}
