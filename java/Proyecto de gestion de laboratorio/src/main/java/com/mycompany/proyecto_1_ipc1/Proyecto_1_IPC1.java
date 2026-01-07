package com.mycompany.proyecto_1_ipc1;

import clases.Experimentos;
import ventanas.logIn1;
import clases.Usuarios;
import java.util.ArrayList;
import clases.Patrones;
import clases.Resultados;
import clases.Serializacion;

public class Proyecto_1_IPC1 {

    public static ArrayList<Usuarios> listaUsuarios = new ArrayList<>();
    public static ArrayList<Experimentos> listaExperimentos = new ArrayList<>();
    public static ArrayList<Patrones> listaPatrones = new ArrayList<>();
    public static ArrayList<Usuarios> listaAsignados = new ArrayList<>();
    public static ArrayList<Resultados> listaResultados = new ArrayList<>();

    public static void main(String[] args) {

        //leer los archivos guardados
        listaUsuarios = Serializacion.leerInvestigador();
        listaExperimentos = Serializacion.leerMuestras();
        listaPatrones = Serializacion.leerPatrones();
        listaAsignados = Serializacion.leerAsignados();
        listaResultados = Serializacion.leerResultados();
        logIn1 ventana = new logIn1();
        ventana.setVisible(true);
        System.out.println(Usuarios.getAutenticado());
        

    }

}
