package Controller;

import Clases.Modelo;
import Clases.Productos;
import Ventanas.Trabajo;

import Ventanas.Resultados;
import Ventanas.ventanaProducir;
import Ventanas.ventanaProducto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import javax.swing.JFileChooser;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

public class Controller implements ActionListener {

    private Modelo modelo;
    private ventanaProducto ventana;
    private ventanaProducir ventanaProducir;
    private Resultados Resultados;
    private DefaultTableModel table = new DefaultTableModel();
    private String codigo = "";
    private String nombre = "";
    private int cantidad = 0;
    private Trabajo Trabajo;
    private Timer timer;
    private String tiempoTotal;
    private int tiempoUni;
    private String tiempoUnidad;
    private int contador = 0;
    private int costo12 = 0;
    private int costos123 = 0;

    public Controller(Modelo modelo, ventanaProducto ventana) {
        this.modelo = modelo;
        this.ventana = ventana;
        this.ventanaProducir = new ventanaProducir();
        this.Resultados = new Resultados();
        this.Trabajo = new Trabajo();
        this.ventana.cargarProducto.addActionListener(this);
        this.ventana.actualizar.addActionListener(this);
        this.ventanaProducir.generar.addActionListener(this);
        this.Resultados.regresarCarga.addActionListener(this);
    }

    public void cargar() {
        JFileChooser fileR = new JFileChooser();

        // Mostrar el diálogo para seleccionar un archivo
        int resultado = fileR.showOpenDialog(null);

        // Si se selecciona un archivo, continuar
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoCSV = fileR.getSelectedFile(); // Obtener el archivo seleccionado

            // Verificar si el archivo no es nulo
            if (archivoCSV != null) {
                try (BufferedReader bufferR = new BufferedReader(new FileReader(archivoCSV))) {
                    String linea;
                    boolean omitirEncabezado = true;

                    // Leer el archivo línea por línea
                    while ((linea = bufferR.readLine()) != null) {

                        // Omitir la primera línea (encabezado)
                        if (omitirEncabezado) {
                            omitirEncabezado = false;
                            continue;
                        }

                        // Dividir la línea en columnas
                        String[] arreglo = linea.split(",");

                        // Crear un objeto Producto a partir de la línea
                        Productos prod = new Productos(arreglo[0], arreglo[1], arreglo[2], arreglo[3]);

                        // Guardar el producto en el modelo
                        this.modelo.guardarProducto(prod);
                    }
                } catch (Exception e) {
                    // Manejar excepciones
                    e.printStackTrace();
                }
            }
        }
    }

    public void mostrarTabla() {
        table.setColumnCount(0);
        table.setRowCount(0);
        String columnas[] = {"Codigo", "Nombre", "Material", "Color"};
        for (String columna : columnas) {
            table.addColumn(columna);
        }
        for (Productos prod : this.modelo.getListaProductos()) {
            String filas[] = {prod.getCode(), prod.getName(), prod.getMaterial(), prod.getColor()};
            table.addRow(filas);
        }
        this.ventana.tablaProducto.setModel(table);
    }

    public void producir1() {
        // Obtén el código desde el campo de texto
        codigo = this.ventanaProducir.campoCodigo.getText();

        // Verifica si el código ingresado es correcto y no está vacío
        if (codigo == null || codigo.isEmpty()) {
            System.out.println("El código no puede estar vacío.");
            return;
        }

        // Busca el producto por su código
        Productos prod = this.modelo.getProducto(codigo);

        // Verifica si se encontró el producto
        if (prod == null) {
            System.out.println("No se encontró el producto con el código: " + codigo);
            return;
        }

        cantidad = Integer.parseInt(this.ventanaProducir.campoCantidad.getText());
        this.Trabajo.setVisible(true);
        iniciarHilo();
    }
//tiempo

    private String formatoTiempo(int segundos) {
        int minutos = segundos / 60;
        segundos = segundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public void iniciarHilo() {
        // Temporizador para actualizar la interfaz gráfica
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                contador++;
                Trabajo.labelTiempo.setText("Tiempo transcurrido: " + formatoTiempo(contador));

            }
        });
        timer.start();
        Thread hilo = new Thread(() -> {

            System.out.println("ejecutando timer");
            int cantidadProductos = 1;
            for (int i = 0; i < cantidad; i++) {
                Controller.this.Trabajo.labelProductos.setText("Productos: " + (cantidadProductos) + "/" + cantidad);
                Productos prod = this.modelo.getProducto(codigo);
                System.out.println("producto" + prod);
                String material = prod.getMaterial();

                int tiempos = tiempos(codigo);
                System.out.println(material);
                String color = prod.getColor();
                System.out.println(color);
                String empaque = "si";
                // tiempo del material
                int tiempoMaterial = tiempos(material);
                int tiempoPintura = tiempos1(color);
                int tiempoEmpaque = 10;

                this.Trabajo.barraEnsamblaje.setValue(0);
                this.Trabajo.barraPintura.setValue(0);
                this.Trabajo.barraEmpaque.setValue(0);

                this.Trabajo.porcentajeEnsamble.setText("0%");
                this.Trabajo.porcentajePintura.setText("0%");
                this.Trabajo.porcentajeEmpaque.setText("0%");

                costo12 = costos1(material);
                costos123 = costos(color);
                System.out.println(costo12);
                System.out.println(costos123);
                Controller.this.Trabajo.barraEnsamblaje.setValue(0);
                Controller.this.Trabajo.barraEnsamblaje.setMaximum(tiempoMaterial);
                Controller.this.Trabajo.barraPintura.setValue(0);
                Controller.this.Trabajo.barraPintura.setMaximum(tiempoPintura);
                Controller.this.Trabajo.barraEmpaque.setValue(0);
                Controller.this.Trabajo.barraEmpaque.setMaximum(tiempoEmpaque);
                // Inicia el temporizador
                // Ensamblaje
                for (int j = -1; j < tiempoMaterial; j++) {
                    Controller.this.Trabajo.barraEnsamblaje.setValue(j + 1);
                    int porcentajeEnsamble = (int) ((j + 1) * 100.0 / tiempoMaterial);
                    Controller.this.Trabajo.porcentajeEnsamble.setText(porcentajeEnsamble + "%");

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                // Pintura
                for (int j = 0; j < tiempoPintura; j++) {
                    Controller.this.Trabajo.barraPintura.setValue(j + 1);

                    int porcentajePintura = (int) ((j + 1) * 100.0 / tiempoMaterial);
                    Controller.this.Trabajo.porcentajePintura.setText(porcentajePintura + "%");

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                // Empaque
                for (int j = 0; j < tiempoEmpaque; j++) {
                    Controller.this.Trabajo.barraEmpaque.setValue(j + 1);

                    int porcentajeEmpaque = (int) ((j + 1) * 100.0 / tiempoEmpaque);
                    Controller.this.Trabajo.porcentajeEmpaque.setText(porcentajeEmpaque + "%");

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                // Detiene el temporizador al finalizar el procesamiento del producto
                cantidadProductos++;
            }
            timer.stop();
            // Limpieza final
            Controller.this.Trabajo.barraEnsamblaje.setValue(0);
            Controller.this.Trabajo.barraPintura.setValue(0);
            Controller.this.Trabajo.barraEmpaque.setValue(0);
            Controller.this.Trabajo.labelTiempo.setText("Tiempo transcurrido: " + formatoTiempo(contador));
            tiempoTotal = formatoTiempo(contador - (cantidad - 1));
            int tiempoUni = ((contador - (cantidad - 1)) / cantidad);
            System.out.println(tiempoUni);
            tiempoUnidad = formatoTiempo(tiempoUni);

            System.out.println("contador" + contador);

            mostrarResultados();
            Controller.this.Resultados.setVisible(true);
            Controller.this.Trabajo.dispose();

        });

        hilo.start();
        System.out.println(codigo);
    }

//manejo de tiempos
    public int tiempos(String material) {
        int tiempo = 0;
        switch (material) {
            case "metal": {
                tiempo = 15;
            }
            return tiempo;
        }
        switch (material) {
            case "madera": {
                tiempo = 25;
            }
            return tiempo;
        }
        switch (material) {
            case "vidrio": {
                tiempo = 10;
            }
            return tiempo;
        }
        switch (material) {
            case "nylon": {
                tiempo = 20;
            }
            return tiempo;
        }
        switch (material) {
            case "hule": {
                tiempo = 10;
            }
            return tiempo;
        }
        switch (material) {
            case "poliester": {
                tiempo = 5;
            }
            return tiempo;
        }
        return 0;

    }

    public int costos1(String material) {
        int cost = 0;
        switch (material) {
            case "metal": {
                cost = 3;
            }
            return cost;
        }
        switch (material) {
            case "madera": {
                cost = 1;
            }
            return cost;
        }
        switch (material) {
            case "vidrio": {
                cost = 6;
            }
            return cost;
        }
        switch (material) {
            case "nylon": {
                cost = 2;
            }
            return cost;
        }
        switch (material) {
            case "hule": {
                cost = 5;
            }
            return cost;
        }
        switch (material) {
            case "poliester": {
                cost = 4;
            }
            return cost;
        }
        return 0;

    }

    public int tiempos1(String color) {
        int tiempo = 0;
        switch (color) {
            case "verde": {
                tiempo = 15;
            }
            return tiempo;
        }
        switch (color) {
            case "negro": {
                tiempo = 25;
            }
            return tiempo;
        }
        switch (color) {
            case "na": {
                tiempo = 0;
            }
            return tiempo;
        }
        switch (color) {
            case "azul": {
                tiempo = 20;
            }
            return tiempo;
        }
        switch (color) {
            case "rojo": {
                tiempo = 10;
            }
            return tiempo;
        }
        switch (color) {
            case "azul": {
                tiempo = 5;
            }
            return tiempo;
        }
        switch (color) {
            case "amarillo": {
                tiempo = 5;
            }
            return tiempo;
        }
        return 0;

    }

    public int costos(String color) {
        int costo = 0;
        switch (color) {
            case "verde": {
                costo = 3;
            }
            return costo;
        }
        switch (color) {
            case "negro": {
                costo = 1;
            }
            return costo;
        }
        switch (color) {
            case "na": {
                costo = 0;
            }
            return costo;
        }
        switch (color) {
            case "azul": {
                costo = 2;
            }
            return costo;
        }
        switch (color) {
            case "rojo": {
                costo = 5;
            }
            return costo;
        }
        switch (color) {
            case "Aamarillo": {
                costo = 4;
            }
            return costo;
        }
        return 0;

    }

    public void mostrarResultados() {

        Productos prod = this.modelo.getProducto(codigo);
        if (prod != null) {
            this.Resultados.resultadoNombre.setText("Nombre: " + prod.getName());
            this.Resultados.resultadoProducto.setText("Codigo: " + prod.getCode());
            this.Resultados.resultadoMaterial.setText("Material: " + prod.getMaterial());
            this.Resultados.resultadoColor.setText("Color: " + prod.getColor());
            this.Resultados.resultadoCantidad.setText("Cantidad: " + cantidad);

            //costo12 = costos1(material);
            //costos123 = costos(color);
            int costoTotal = ((costo12 + costos123) * cantidad);
            int costo1 = (costo12 + costos123);
            System.out.println(costoTotal);
            System.out.println(costo1);
            System.out.println("tiempo total" + tiempoTotal);
            this.Resultados.resultadoCostoTotal.setText("Costo Total: " + "Q." + String.valueOf(costoTotal) + ".00");
            this.Resultados.costoUnidad.setText("Costo c/u: " + "Q." + String.valueOf(costo1) + ".00");

            this.Resultados.tiempoTotal.setText("Tiempo total: " + tiempoTotal);
            this.Resultados.tiempoUnidad.setText("Tiempo c/u: " + tiempoUnidad);

        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.ventana.cargarProducto) {
            cargar();
            mostrarTabla();
        } else if (e.getSource() == this.ventana.actualizar) {
            this.ventanaProducir.setVisible(true);

        } else if (e.getSource() == this.ventanaProducir.generar) {
            producir1();
            //this.ventana.dispose();
            this.ventanaProducir.dispose();
            //this.ventana.dispose();

        } else if (e.getSource() == this.Resultados.regresarCarga) {

            // Resetear el contador a 0
            contador = 0;

            this.Resultados.dispose();

        }
    }
}
