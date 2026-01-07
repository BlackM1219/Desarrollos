package clases;

import java.io.Serializable;
import java.util.ArrayList;

public class Usuarios implements Serializable {

    private static Usuarios Autenticado;

    public String nombre;
    public String pass;
    public String genero;
    public String codigo;
    public int experimentos;
    public ArrayList<String> muestrasAsignadas;

    public Usuarios(String name, String pass, String genero, String codigo, int experimentos) {
        this.nombre = name;
        this.pass = pass;
        this.genero = genero;
        this.codigo = codigo;
        this.experimentos = experimentos;
        this.muestrasAsignadas = new ArrayList<>();
    }

    // devuelme el codigo
    public String getCodigo() {
        return codigo;
    }

    // devuelve nombre
    public  String getName() {
        return nombre;
    }

    public String getPass() {
        return pass;
    }

    public int getExperimentos() {
        return experimentos;
    }

    public String getGenero() {
        return genero;
    }

    // Edita nombre
    public void setCod(String codigo) {
        this.codigo = codigo;

    }

    public void setName(String nombre) {
        this.nombre = nombre;

    }

    public void setPass(String pass) {
        this.pass = pass;

    }

    public void setExperimentos(int experimentos) {
        this.experimentos = experimentos;

    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    //metodo para asignar muestras 
    public void asignarMuestras(String muestra) {
        this.muestrasAsignadas.add(muestra);
    }

    //metodo para obtener la lista de muestras asignadas
    public ArrayList<String> getMuestras() {
        return muestrasAsignadas;
    }

    //metodos para obtener al usuario autenticado
    public static Usuarios getAutenticado() {
        return Autenticado;
    }

    public static void setAutenticado(Usuarios usuario) {
        Autenticado = usuario;
    }
}
