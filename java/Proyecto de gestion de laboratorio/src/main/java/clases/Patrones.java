/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.io.Serializable;

/**
 *
 * @author AMLopezY
 */
public class Patrones implements Serializable {

    public String nombre;
    public String codigo;
    public String acciones;
    public int matriz[][];

    public Patrones( String codigo,String name, String acciones, int matriz[][]) {
        this.codigo = codigo;
        this.nombre = name;
        this.acciones = acciones;
        this.matriz = matriz;
    }

    public String getCode() {
        return codigo;
    }
    
    public String getName(){
    return nombre;
    }
    public int[][] getMatriz(){
    return matriz;
}

}
