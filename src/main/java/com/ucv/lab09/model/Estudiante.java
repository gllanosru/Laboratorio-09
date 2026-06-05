package com.ucv.lab09.model;

import java.io.Serializable;
import java.text.DecimalFormat;

public abstract class Estudiante implements Serializable, IConstantes {

    // ATRIBUTOS
    String codigo;
    String nombre;
    String apellido;
    String semestreIngreso;

    //CONSTRUCTOR VACIO
    public Estudiante(){
    }

    //CONSTRUCTORES
    public Estudiante(String nombre, String apellido, String semestreIngreso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.semestreIngreso = semestreIngreso;
    }
    //ENCAPSULAMIENTO DE DATOS - Metodos Setter y Getter
    public String getCodigo()                              {         return codigo;                            }
    public void setCodigo(String codigo)                   {         this.codigo = codigo;                     }
    public String getNombre()                              {         return nombre;                            }
    public void setNombre(String nombre)                   {         this.nombre = nombre;                     }
    public String getApellido()                            {         return apellido;                          }
    public void setApellido(String apellido)               {         this.apellido = apellido;                 }
    public String getSemestreIngreso()                     {         return semestreIngreso;                   }
    public void setSemestreIngreso(String semestreIngreso) {         this.semestreIngreso = semestreIngreso;   }

    //METODOS ADICIONALES
    public String MostrarInfo() {
        DecimalFormat df = new DecimalFormat("## 0.00");
        return  "\nCodigo \t\t: "                + getCodigo()+
                "\nNombres \t\t: "               + getNombre() +
                "\nApellidos \t\t: "             + getApellido() +
                "\nSemestre Ingreso \t\t: "      + getSemestreIngreso()+
                "\nPago Parcial \t\t: "          + df.format(pagoParcialPension())+
                "\nDescuentos \t\t: "            + df.format(descuentos())+
                "\nPago Final \t\t: "            + df.format(pagoFinalPension());
    }

    public double pagoFinalPension(){
        //pago parcial de pensión - descuentos
        return pagoParcialPension() - descuentos();
    }

    //METODOS ABSTRACTOS
        public abstract double pagoParcialPension();
        public abstract double descuentos();
}
