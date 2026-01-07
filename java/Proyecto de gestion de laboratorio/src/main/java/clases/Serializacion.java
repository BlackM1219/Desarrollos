/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import com.mycompany.proyecto_1_ipc1.Proyecto_1_IPC1;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Serializacion {

    //investigador
    public static void guardarInvestigador() {
        try {
            FileOutputStream fileStream = new FileOutputStream("investigadores.bin");
            ObjectOutputStream objectStream = new ObjectOutputStream(fileStream);
            objectStream.writeObject(Proyecto_1_IPC1.listaUsuarios);
            objectStream.close();
            fileStream.close();

        } catch (Exception e) {
        }
    }

    //muestras
    public static void guardarMuestra() {
        try {
            FileOutputStream fileStream1 = new FileOutputStream("muestras.bin");
            ObjectOutputStream objectStream1 = new ObjectOutputStream(fileStream1);
            objectStream1.writeObject(Proyecto_1_IPC1.listaExperimentos);
            objectStream1.close();
            fileStream1.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar");
        }
    }

    //patrones
    public static void guardarPatrones() {
        try {
            FileOutputStream fileStream = new FileOutputStream("Patrones.bin");
            ObjectOutputStream objectStream = new ObjectOutputStream(fileStream);
            objectStream.writeObject(Proyecto_1_IPC1.listaPatrones);
            objectStream.close();
            fileStream.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar");
        }
    }

    //GUARDAR ASIGNADOS
    public static void guardarAsignados() {
        try (FileOutputStream fileStream = new FileOutputStream("asignados.bin"); ObjectOutputStream objectStream = new ObjectOutputStream(fileStream)) {
            objectStream.writeObject(Proyecto_1_IPC1.listaUsuarios); // Serializa la lista de usuarios

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar");
            e.printStackTrace();
        }
    }

    //guardar resultados
    public static void guardarResultados(ArrayList<Resultados> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("resultados.bin"))) {
            out.writeObject(lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // LEER ARCHIVOS
    //RESULTADOS
    public static ArrayList<Resultados> leerResultados() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("resultados.bin"))) {
        return (ArrayList<Resultados>) in.readObject();
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
        return new ArrayList<>(); // En caso de error, devolver lista vacía
    }
}

    //ASIGNADOS
    public static ArrayList<Usuarios> leerAsignados() {
        ArrayList<Usuarios> listaUsuarios = null;
        try (FileInputStream fileIn = new FileInputStream("asignados.bin"); ObjectInputStream in = new ObjectInputStream(fileIn)) {
            listaUsuarios = (ArrayList<Usuarios>) in.readObject();
            System.out.println("Cargados con exito");
        } catch (Exception e) {
            System.out.println("no se cargaron");
            e.printStackTrace();
        }
        return listaUsuarios;
    }

    //INVESTIGADORES
    public static ArrayList<Usuarios> leerInvestigador() {
        ArrayList<Usuarios> lista = new ArrayList<>();
        try {
            FileInputStream fileStream = new FileInputStream("investigadores.bin");
            ObjectInputStream objectStream = new ObjectInputStream(fileStream);
            lista = (ArrayList<Usuarios>) objectStream.readObject();

        } catch (Exception e) {
        }
        return lista;
    }

    //MUESTRAS
    public static ArrayList<Experimentos> leerMuestras() {
        ArrayList<Experimentos> lista = new ArrayList<>();
        try {
            FileInputStream fileStream = new FileInputStream("muestras.bin");
            ObjectInputStream objectStream = new ObjectInputStream(fileStream);
            lista = (ArrayList<Experimentos>) objectStream.readObject();

        } catch (Exception e) {
        }
        return lista;
    }

    // patrones
    public static ArrayList<Patrones> leerPatrones() {
        ArrayList<Patrones> lista = new ArrayList<>();
        try {
            FileInputStream fileStream = new FileInputStream("Patrones.bin");
            ObjectInputStream objectStream = new ObjectInputStream(fileStream);
            lista = (ArrayList<Patrones>) objectStream.readObject();

        } catch (Exception e) {
        }
        return lista;
    }

}
