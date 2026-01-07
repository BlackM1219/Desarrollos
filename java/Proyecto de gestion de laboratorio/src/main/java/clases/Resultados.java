/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.io.Serializable;

/**
 *
 * @author BlackMurder
 */
public class Resultados implements Serializable {
    public int numero;
    public String muestra;
    public String patron;
    public String fecha;
    public String hora;
    public String resultado;

    public Resultados(int numero, String muestra, String patron, String fecha, String hora, String resultado) {
        this.numero = numero;
        this.muestra = muestra;
        this.patron = patron;
        this.fecha = fecha;
        this.hora = hora;
        this.resultado = resultado;
    }
}
