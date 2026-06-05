package com.ucv.lab09.model;

public class EstudiantePregrado extends Estudiante {
    private String categoria;
    private double promedioPonderado;
    private String coleProc;
    private static int contadorPre = 0;

    // CONSTRUCTORES
    public EstudiantePregrado(String nombre, String apellido, String semestreIngreso,
                                String categoria, double promedioPonderado, String coleProc) {
        super(nombre, apellido, semestreIngreso);
        this.categoria = categoria;
        this.promedioPonderado = promedioPonderado;
        this.coleProc = coleProc;

        // Autogenerar codigo
        this.setCodigo(generarCodigoPregrado());
    }

    //ENCAPSULAMIENTO DE DATOS - Metodos Getter y Setter
    public String getCategoria()                                {   return categoria;                               }
    public void setCategoria(String categoria)                  {   this.categoria = categoria;                     }
    public double getPromedioPonderado()                        {   return promedioPonderado;                       }
    public void setPromedioPonderado(double promedioPonderado)  {   this.promedioPonderado = promedioPonderado;     }
    public String getColeProc()                                 {   return coleProc;                                }
    public void setColeProc(String coleProc)                    {   this.coleProc = coleProc;                       }

    private String generarCodigoPregrado(){
        contadorPre++;
        return String.format("EPRE%04d", contadorPre);
    }

    //CONSTRUCCION DE METODOS ABSTRACTOS HEREDADOS
    @Override
    public double pagoParcialPension(){ // utilizammos if / else if para preguntar si la Categoria es (A o B)
        if (categoria.equalsIgnoreCase("A")){
            return coleProc.equalsIgnoreCase("Estatal") ? 320.0 : 450.0;
        } else if (categoria.equalsIgnoreCase("B")){
            return coleProc.equalsIgnoreCase("Estatal") ? 300.0 : 420.0;
        }
        return 0.0;
    }

    @Override
    public double descuentos(){
        if(promedioPonderado > 13){
            return pagoParcialPension() * 0.08;
        }
        return 0.0;
    }

    @Override
    public String MostrarInfo(){
        return "ESTUDIANTE DE PREGRADO: " + super.MostrarInfo() +
                "\nCategoría\t\t: " + categoria +
                "\nPromedio Ponderado\t\t: " + promedioPonderado +
                "\nColegio Procedencial\t\t: " +  coleProc + "\n";
    }
}
