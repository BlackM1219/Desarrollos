
import Controller.Controller;
import Clases.Modelo;
import Ventanas.ventanaProducto;



public class Practica1 {

   
    public static void main(String[] args) {
        Modelo modelo = new Modelo();
        ventanaProducto ventana = new ventanaProducto();
        Controller controlador = new Controller(modelo, ventana);
        ventana.setVisible(true);
    }
    
}
