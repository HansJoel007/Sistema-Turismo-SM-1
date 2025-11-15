package com.sistematurismo.vista;

import com.sistematurismo.config.AppInjector;
import com.sistematurismo.modelo.Turista;
import java.awt.Window;
import java.util.List;
import javax.swing.JOptionPane;

/** Formulario para gestionar Turistas (vista). */
public class TuristaView extends javax.swing.JDialog {

    public TuristaView(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jLabelCedula = new javax.swing.JLabel();
        jLabelNombre = new javax.swing.JLabel();
        jLabelEdad = new javax.swing.JLabel();
        jLabelDestino = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        cmbDestino = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaListado = new javax.swing.JTextArea();
        btnMostrarTodos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Turistas");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitulo.setText("Formulario Turista");

        jLabelCedula.setText("Cédula");
        jLabelNombre.setText("Nombre");
        jLabelEdad.setText("Edad");
        jLabelDestino.setText("Destino preferido");

        cmbDestino.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Santa Marta", "Cartagena", "Bogotá", "Medellín", "Otra"
        }));

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(evt -> btnRegistrarActionPerformed(evt));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(evt -> btnLimpiarActionPerformed(evt));

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(evt -> btnCerrarActionPerformed(evt));

        txtAreaListado.setColumns(20);
        txtAreaListado.setRows(5);
        txtAreaListado.setEditable(false);
        jScrollPane1.setViewportView(txtAreaListado);

        btnMostrarTodos.setText("Mostrar todos");
        btnMostrarTodos.addActionListener(evt -> btnMostrarTodosActionPerformed(evt));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelCedula)
                            .addComponent(jLabelNombre)
                            .addComponent(jLabelEdad)
                            .addComponent(jLabelDestino))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCedula)
                            .addComponent(txtNombre)
                            .addComponent(txtEdad)
                            .addComponent(cmbDestino, 0, 170, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnMostrarTodos))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegistrar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(18, 18, 18)
                        .addComponent(btnCerrar)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCedula)
                    .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEdad)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMostrarTodos))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelDestino)
                    .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnCerrar))
                .addContainerGap(40, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 230,
                        javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        Window owner = getOwner();
        if (!(owner instanceof Menu)) {
            JOptionPane.showMessageDialog(this,
                    "No se encontró el menú principal para acceder a los servicios.");
            return;
        }
        Menu menu = (Menu) owner;
        AppInjector di = menu.getInjector();

        String cedula = txtCedula.getText().trim();
        String nombre = txtNombre.getText().trim();
        String edadStr = txtEdad.getText().trim();
        String destino = (String) cmbDestino.getSelectedItem();

        if (cedula.isBlank() || nombre.isBlank() || edadStr.isBlank()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.");
            return;
        }

        try {
            int id = Integer.parseInt(cedula);
            int edad = Integer.parseInt(edadStr);

            // username/password básicos para persistencia local
            Turista t = new Turista(id, "turista" + id, "1234", nombre, edad, destino);
            di.turistaController.registrar(t);

            JOptionPane.showMessageDialog(this, "Turista registrado correctamente.");
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Cédula y edad deben ser numéricos.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        txtCedula.setText(null);
        txtNombre.setText(null);
        txtEdad.setText(null);
    }

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void btnMostrarTodosActionPerformed(java.awt.event.ActionEvent evt) {
        Window owner = getOwner();
        if (!(owner instanceof Menu)) {
            JOptionPane.showMessageDialog(this,
                    "No se encontró el menú principal para acceder a los servicios.");
            return;
        }
        Menu menu = (Menu) owner;
        AppInjector di = menu.getInjector();

        txtAreaListado.setText("");
        try {
            List<Turista> lista = di.turistaController.listar();
            for (Turista t : lista) {
                txtAreaListado.append(t.getId() + " - " + t.getNombre()
                        + " (" + t.getDestinoPreferido() + ")\n");
            }
            if (lista.isEmpty()) {
                txtAreaListado.append("(No hay turistas registrados todavía)");
            }
        } catch (Exception ex) {
            txtAreaListado.setText("Error listando turistas: " + ex.getMessage());
        }
    }

    // Variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMostrarTodos;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmbDestino;
    private javax.swing.JLabel jLabelCedula;
    private javax.swing.JLabel jLabelDestino;
    private javax.swing.JLabel jLabelEdad;
    private javax.swing.JLabel jLabelNombre;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextArea txtAreaListado;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtNombre;
}
