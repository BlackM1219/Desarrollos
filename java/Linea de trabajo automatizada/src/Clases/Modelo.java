package Clases;

import java.util.ArrayList;

public class Modelo {

    public static ArrayList<Productos> listaProductos;

    public Modelo() {
        this.listaProductos = new ArrayList<>();
    }

    public void guardarProducto(Productos producto) {
        this.listaProductos.add(producto);
    }

    public ArrayList<Productos> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Productos> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public Productos getProducto(String codigo) {
        System.out.println("Buscando producto con código: " + codigo);  
        for (Productos prod : listaProductos) {
             
            if (prod.getCode().equals(codigo)) {
                
                return prod;
            }
        }
        System.out.println("No se encontró producto con el código: " + codigo);
        return null;
    }

}
