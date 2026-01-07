package clases;

import java.io.Serializable;

public class Experimentos implements Serializable {

    public String codigo;
    public String descripcion;
    public String estado;
    public String acciones;
    public int matriz[][];

    public Experimentos(String codigo, String descripcion, String estado, int matriz[][]) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.matriz = matriz;

    }

    public String getExp() {
        return codigo;
    }
    public int[][] getMatriz(){
    return matriz;
}
}
