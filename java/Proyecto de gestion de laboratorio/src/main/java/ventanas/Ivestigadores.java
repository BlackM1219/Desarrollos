/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ventanas;

import clases.Experimentos;
import clases.Patrones;
import clases.Resultados;
import clases.Serializacion;
import com.mycompany.proyecto_1_ipc1.Proyecto_1_IPC1;
import java.awt.event.WindowListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import clases.Usuarios;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author BlackMurder
 */
public class Ivestigadores extends javax.swing.JFrame {

    public static DefaultTableModel tableInvestigadores = new DefaultTableModel();

    public Ivestigadores() {
        initComponents();
        llenarPatron();
        llenarMuestra();
        //Serializacion.leerResultados();
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        //hace que cuando se cierre regrese al login
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                Serializacion.guardarResultados(Proyecto_1_IPC1.listaResultados);
                // Crear y mostrar el nuevo JFrame (logIn1)
                logIn1 otroJFrame = new logIn1();
                otroJFrame.setVisible(true);
                dispose();
            }
        });
        //limpia la tabla
        tableInvestigadores.setRowCount(0);
        tableInvestigadores.setColumnCount(0);
        //columnas 
        String[] columnas = {"No.", "Muestra", "Patron", "Fecha", "Hora", "resultado"};
        for (String columna : columnas) {
            tableInvestigadores.addColumn(columna);
        }
        for (Resultados res : Proyecto_1_IPC1.listaResultados) {
            Object[] filas = {res.numero, res.muestra, res.patron, res.fecha, res.hora, res.resultado};
            tableInvestigadores.addRow(filas);
        }
        tablaResultados.setModel(tableInvestigadores);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        campoMuestra = new javax.swing.JComboBox<>();
        campoPatron = new javax.swing.JComboBox<>();
        analizar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaResultados = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Muestra");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Patron a analizar");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Resultados");

        campoMuestra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoMuestraActionPerformed(evt);
            }
        });

        campoPatron.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoPatronActionPerformed(evt);
            }
        });

        analizar.setText("Analizar");
        analizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                analizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(87, 87, 87)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(campoMuestra, 0, 164, Short.MAX_VALUE)
                            .addComponent(campoPatron, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(293, Short.MAX_VALUE)
                .addComponent(analizar)
                .addGap(277, 277, 277))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(campoMuestra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(campoPatron, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(analizar)
                .addGap(20, 20, 20)
                .addComponent(jLabel4)
                .addGap(93, 93, 93))
        );

        jTabbedPane1.addTab("Analisis", jPanel4);

        tablaResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tablaResultados);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 664, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Resultados", jPanel3);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Investigador "+ Usuarios.getAutenticado().getName());

        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setText("Cerrar Sesion");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(69, 69, 69))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jButton2))
                .addGap(39, 39, 39))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Serializacion.guardarResultados(Proyecto_1_IPC1.listaResultados);
        logIn1 login = new logIn1();
        login.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed
    //llenar el campoPatron
    private void llenarPatron() {
        campoPatron.removeAllItems();
        for (Patrones patron : Proyecto_1_IPC1.listaPatrones) {
            campoPatron.addItem(patron.getName());
        }
    }

    //llenar campoMuestra con los asignados al usuario
    private void llenarMuestra() {
        campoMuestra.removeAllItems();
        for (String usuario : Usuarios.getAutenticado().getMuestras()) {
            campoMuestra.addItem(usuario);
        }

    }


    private void campoPatronActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoPatronActionPerformed

    }//GEN-LAST:event_campoPatronActionPerformed

    private void campoMuestraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoMuestraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoMuestraActionPerformed

    public void reporte1(String codigo, int[][] matriz1, int[][] matrizTemp1, int[][] matrizTemp2, int[][] matrizTemp3, int[][] matriz2, int[][] matriz3 ) {
        try {
            String ruta = codigo + ".html";
            File archivo = new File(ruta);
            if (archivo.exists() == false) {
                archivo.createNewFile();
                System.out.println("Archivo HTML creado en: " + archivo.getAbsolutePath());
            }
            FileWriter fileWriter = new FileWriter(archivo);
            BufferedWriter buffer = new BufferedWriter(fileWriter);

            String html = "<html>"
                    + "<body>";

            // Mostrar matriz1
            html += "<h2>Matriz Muestra (matriz1):</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matriz1.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matriz1[i].length; j++) {
                    html += "<td>" + matriz1[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            // Mostrar matrizTemp1
            html += "<h2>Matriz multiplicada por 3 (matrizTemp1):</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matrizTemp1.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matrizTemp1[i].length; j++) {
                    html += "<td>" + matrizTemp1[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            // Mostrar matrizTemp2
            html += "<h2>Matriz multiplicada por 7 (matrizTemp2):</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matrizTemp2.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matrizTemp2[i].length; j++) {
                    html += "<td>" + matrizTemp2[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            // Mostrar matrizTemp3
            html += "<h2>Resultado de la multiplicación de matrizTemp1 y matrizTemp2 (matrizTemp3):</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matrizTemp3.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matrizTemp3[i].length; j++) {
                    html += "<td>" + matrizTemp3[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            // Mostrar matriz2 (resultado de la división modular)
            html += "<h2>Resultado de la división modular por 2 (matriz2):</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matriz2.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matriz2[i].length; j++) {
                    html += "<td>" + matriz2[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            // Mostrar mtriz patron
            html += "<h2>Matriz Patron:</h2>"
                    + "<table border='1'>";
            for (int i = 0; i < matriz3.length; i++) {
                html += "<tr>";
                for (int j = 0; j < matriz3[i].length; j++) {
                    html += "<td>" + matriz3[i][j] + "</td>";
                }
                html += "</tr>";
            }
            html += "</table>";

            html += "</body></html>";

            buffer.write(html);
            buffer.close();
            fileWriter.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String compararMatrices(int[][] matriz1, int[][] matriz2) {
        // Verifica si las dimensiones de ambas matrices son iguales
        if (matriz1.length != matriz2.length || matriz1[0].length != matriz2[0].length) {
            return "Fallido";
        }

        // Comparar las matrices elemento por elemento
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                if (matriz1[i][j] != matriz2[i][j]) {
                    return "Fallido"; // Si algún elemento es diferente, el análisis falla
                }
            }
        }

        // Si todas las comparaciones son exitosas, el análisis es exitoso
        return "Exitoso";
    }

    private void analizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_analizarActionPerformed
        // acceder a la matriz desde aqui
        String muestra = (String) campoMuestra.getSelectedItem();
        String patron = (String) campoPatron.getSelectedItem();
        int[][] matriz1 = null;
        int[][] matriz3 = null;
        

        for (Experimentos exp : Proyecto_1_IPC1.listaExperimentos) {
            if (exp.getExp().equals(muestra)) {
                matriz1 = exp.getMatriz();
                break;
            }
        }
        for (Patrones pat : Proyecto_1_IPC1.listaPatrones) {
            if (pat.getName().equals(patron)) {
                matriz3 = pat.getMatriz();
                break;
            }
        }

        if (matriz1 != null) {
            // Crear una nueva matriz con el mismo tamaño que matriz1
            int[][] matrizTemp1 = new int[matriz1.length][matriz1[0].length];
            int[][] matrizTemp2 = new int[matriz1.length][matriz1[0].length];
            int[][] matrizTemp3 = new int[matriz1.length][matriz1[0].length];
            int[][] matriz2 = new int[matrizTemp3.length][matrizTemp3[0].length];
            

            // Multiplicar cada elemento de matriz1 por 3 y guardar el resultado en matrizTemp1
            for (int i = 0; i < matriz1.length; i++) {
                for (int j = 0; j < matriz1[i].length; j++) {
                    matrizTemp1[i][j] = matriz1[i][j] * 3;
                }
            }
            for (int i = 0; i < matriz1.length; i++) {
                for (int j = 0; j < matriz1[i].length; j++) {
                    matrizTemp2[i][j] = matriz1[i][j] * 7;
                }
            }
            //multiplicacion de matrizTemp1xmatrizTemp2
            for (int i = 0; i < matrizTemp1.length; i++) {
                for (int j = 0; j < matrizTemp2[0].length; j++) {
                    matrizTemp3[i][j] = 0; // Inicializar el valor
                    for (int k = 0; k < matrizTemp1[0].length; k++) {
                        matrizTemp3[i][j] += matrizTemp1[i][k] * matrizTemp2[k][j];
                    }
                }
            }
            //division modular
            for (int i = 0; i < matrizTemp3.length; i++) {
                for (int j = 0; j < matrizTemp3[i].length; j++) {
                    matriz2[i][j] = matrizTemp3[i][j] % 2;
                }
            }

            reporte1("reporte_" + muestra + "_" + patron, matriz1, matrizTemp1, matrizTemp2, matrizTemp3, matriz2, matriz3);
            int num = tableInvestigadores.getRowCount() + 1;
            String resultado = compararMatrices(matriz2, matriz3);
            JOptionPane.showMessageDialog(null,"El resultado " + resultado);
            tableInvestigadores.addRow(new Object[]{num, muestra, patron, java.time.ZonedDateTime.now(), java.time.LocalTime.now(), resultado});

            String fecha = java.time.ZonedDateTime.now().toString();
            String hora = java.time.LocalTime.now().toString();

            // Crear un objeto Resultado
            Resultados nuevoResultado = new Resultados(num, muestra, patron, fecha, hora, resultado);

            // Agregar a la lista de resultados
            Proyecto_1_IPC1.listaResultados.add(nuevoResultado);

            // Actualizar la tabla
            ((DefaultTableModel) tablaResultados.getModel()).fireTableDataChanged();
            //Serializacion.guardarResultados(Proyecto_1_IPC1.listaResultados);
        }

    }//GEN-LAST:event_analizarActionPerformed
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Ivestigadores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ivestigadores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ivestigadores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ivestigadores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ivestigadores().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton analizar;
    private javax.swing.JComboBox<String> campoMuestra;
    private javax.swing.JComboBox<String> campoPatron;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tablaResultados;
    // End of variables declaration//GEN-END:variables
}
