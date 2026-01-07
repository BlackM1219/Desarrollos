package Clases;

import java.io.Serializable;
import java.util.ArrayList;

public class Productos implements Serializable {

    private String codigo;
    private String nombre;
    private String material;
    private String color;

    public Productos(String codigo, String nombre, String material, String color) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.material = material;
        this.color = color;
    }

    public String getCode() {
        return codigo;
    }

    public String getName() {
        return nombre;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

}
