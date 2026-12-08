/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import modelo.ConsolaVideojuegos;
import modelo.EquipoReparacion;
import modelo.Laptop;
import modelo.Smartphone;
import servicio.GestorTaller;
import java.util.ArrayList;
    
/**
 *
 * @author Home
 */
public class FrmTechRepair extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmTechRepair.class.getName());

    /**
     * Creates new form FrmTechRepair
     */
    private GestorTaller gestor = new GestorTaller();
    private DefaultTableModel modeloTabla;

    public FrmTechRepair() {
        initComponents();
        configurarInicial();
    }

    private void configurarInicial() {
        spnHoras.setModel(new SpinnerNumberModel(1, 1, 40, 1));
        spnControles.setModel(new SpinnerNumberModel(0, 0, 4, 1));
        
        modeloTabla = (DefaultTableModel) jTable1.getModel();
        
        rdoNormal.setSelected(true);
        actualizarControlesPorTipo();
        actualizarTablaYTotal();
    }

    private void actualizarControlesPorTipo() {
        String tipo = cmbTipoEquipo.getSelectedItem().toString();
        
        cmbSistemaOperativo.setEnabled(false);
        chkCambioPantalla.setEnabled(false);
        chkLaptopGamer.setEnabled(false);
        chkRespuesto.setEnabled(false);
        spnControles.setEnabled(false);

        if (tipo.equals("Smartphone")) {
            cmbSistemaOperativo.setEnabled(true);
            chkCambioPantalla.setEnabled(true);
        } else if (tipo.equals("Laptop")) {
            chkLaptopGamer.setEnabled(true);
            chkRespuesto.setEnabled(true);
        } else if (tipo.equals("Consola de Videojuegos")) {
            spnControles.setEnabled(true);
        }
    }

    private void actualizarTablaYTotal() {
        modeloTabla.setRowCount(0);
        String filtroSeleccionado = cmbFiltroEstado.getSelectedItem().toString().trim()
                                    .toUpperCase().replace(" ", "");
        
        ArrayList<EquipoReparacion> lista = gestor.filtrarPorEstado(filtroSeleccionado);
        for (EquipoReparacion eq : lista) {
            modeloTabla.addRow(new Object[]{
                eq.getCodigoOrden(),
                eq.getNombreCliente(),
                eq.getTipoEquipo(),
                eq.getEspecificacionTecnica(),
                eq.getUrgencia(),
                eq.getEstado(),
                String.format("L %.2f", eq.calcularPresupuesto())
            });
        }
        
        jLabel14.setText(String.format("L %.2f", gestor.calcularRecaudacionTotal()));
    }

    private void limpiarFormulario() {
        txtNombreCliente.setText("");
        txtFallaReportada.setText("");
        spnHoras.setValue(1);
        rdoNormal.setSelected(true);
        chkRespaldo.setSelected(false);
        chkLimpeza.setSelected(false);
        chkCambioPantalla.setSelected(false);
        chkLaptopGamer.setSelected(false);
        chkRespuesto.setSelected(false);
        spnControles.setValue(0);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpUrgencias = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnAvanzar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNombreCliente = new javax.swing.JTextField();
        txtFallaReportada = new javax.swing.JTextField();
        spnHoras = new javax.swing.JSpinner();
        cmbTipoEquipo = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        rdoNormal = new javax.swing.JRadioButton();
        rdoGarantia = new javax.swing.JRadioButton();
        rdoPrioritario = new javax.swing.JRadioButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        chkRespaldo = new javax.swing.JCheckBox();
        chkLimpeza = new javax.swing.JCheckBox();
        chkCambioPantalla = new javax.swing.JCheckBox();
        chkLaptopGamer = new javax.swing.JCheckBox();
        chkRespuesto = new javax.swing.JCheckBox();
        cmbSistemaOperativo = new javax.swing.JComboBox<>();
        spnControles = new javax.swing.JSpinner();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        cmbFiltroEstado = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Registro de Equipo");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Seleccion y Opcciones");

        btnRegistrar.setText("Registrar Orden");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnAvanzar.setText("Avanzar Estado");
        btnAvanzar.addActionListener(this::btnAvanzarActionPerformed);

        jLabel3.setText("Nombre del Cliente");

        jLabel4.setText("Falla reportada");

        jLabel5.setText("Tipo de Equipo");

        jLabel6.setText("Horas de mano de obra");

        spnHoras.setModel(new javax.swing.SpinnerNumberModel(1, 1, 40, 1));

        cmbTipoEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Smartphone", "Laptop", "Consola de Videojuegos" }));
        cmbTipoEquipo.addActionListener(this::cmbTipoEquipoActionPerformed);

        jLabel7.setText("Urgencia");

        jLabel8.setText("Servicios Adcionales");

        grpUrgencias.add(rdoNormal);
        rdoNormal.setSelected(true);
        rdoNormal.setText("Normal");
        rdoNormal.addActionListener(this::rdoNormalActionPerformed);

        grpUrgencias.add(rdoGarantia);
        rdoGarantia.setText("Garantia");

        grpUrgencias.add(rdoPrioritario);
        rdoPrioritario.setText("Prioritario");
        rdoPrioritario.addActionListener(this::rdoPrioritarioActionPerformed);

        jLabel9.setText("Opciones  Especificas");

        jLabel10.setText("Sistema   Operativo");

        chkRespaldo.setText("Respaldo de Datos");

        chkLimpeza.setText("Limpieza Interna");

        chkCambioPantalla.setText("Cambio de Pantalla");

        chkLaptopGamer.setText("Laptop Gamer");

        chkRespuesto.setText("Repuesto Importado");
        chkRespuesto.addActionListener(this::chkRespuestoActionPerformed);

        cmbSistemaOperativo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Android", "iOS" }));
        cmbSistemaOperativo.addActionListener(this::cmbSistemaOperativoActionPerformed);

        spnControles.setModel(new javax.swing.SpinnerNumberModel(0, 0, 4, 1));

        jLabel11.setText("Cantidad de Controles");

        jLabel12.setText("Filtrar por Estado");

        cmbFiltroEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Recibido", "En _Diagnostico", "Listo _Entrega", " " }));
        cmbFiltroEstado.addActionListener(this::cmbFiltroEstadoActionPerformed);

        jScrollPane1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Orden", "Cliente", "Tipo", "Especificaciones", "Urgencia", "Estado", "Presupuesto"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Recaudacion Proyectada Total:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setText("0.00");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74))
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAvanzar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(302, 302, 302))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtNombreCliente)
                                .addComponent(txtFallaReportada, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(rdoGarantia, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(rdoPrioritario, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(cmbSistemaOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                                .addGap(237, 237, 237)
                                                .addComponent(spnControles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(159, 159, 159))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(2, 2, 2)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(chkLaptopGamer)
                                                .addComponent(chkCambioPantalla)
                                                .addComponent(chkRespuesto))))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(rdoNormal, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(127, 127, 127)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(chkRespaldo)
                                    .addComponent(chkLimpeza)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(203, 203, 203)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtNombreCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFallaReportada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTipoEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(spnHoras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdoNormal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdoPrioritario))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(chkRespaldo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(chkLimpeza)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(rdoGarantia)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cmbSistemaOperativo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chkCambioPantalla)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkLaptopGamer)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkRespuesto)
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spnControles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAvanzar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14)
                    .addComponent(jLabel13))
                .addGap(23, 23, 23))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rdoNormalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoNormalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdoNormalActionPerformed

    private void rdoPrioritarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoPrioritarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdoPrioritarioActionPerformed

    private void chkRespuestoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkRespuestoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkRespuestoActionPerformed

    private void cmbTipoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoEquipoActionPerformed
        // TODO add your handling code here:
        actualizarControlesPorTipo();
    }//GEN-LAST:event_cmbTipoEquipoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // TODO add your handling code here:
        try {
        String cliente = txtNombreCliente.getText();
        String falla = txtFallaReportada.getText();
        int horas = (int) spnHoras.getValue();
        boolean respaldo = chkRespaldo.isSelected();
        boolean limpieza = chkLimpeza.isSelected(); 

        String urgencia = "NORMAL";
        if (rdoPrioritario.isSelected()) {
            urgencia = "PRIORITARIO";
        } else if (rdoGarantia.isSelected()) {
            urgencia = "GARANTIA";
        }

        String tipo = cmbTipoEquipo.getSelectedItem().toString();
        EquipoReparacion nuevaOrden = null;

        if (tipo.equals("Smartphone")) {
            String so = cmbSistemaOperativo.getSelectedItem().toString();
            boolean pantalla = chkCambioPantalla.isSelected();
            nuevaOrden = new Smartphone(cliente, falla, urgencia, horas, respaldo, limpieza, so, pantalla);
            
        } else if (tipo.equals("Laptop")) {
            boolean gamer = chkLaptopGamer.isSelected();
            boolean repuesto = chkRespuesto.isSelected(); 
            nuevaOrden = new Laptop(cliente, falla, urgencia, horas, respaldo, limpieza, gamer, repuesto);
            
        } else if (tipo.equals("Consola de Videojuegos")) {
            int controles = (int) spnControles.getValue();
            nuevaOrden = new ConsolaVideojuegos(cliente, falla, urgencia, horas, respaldo, limpieza, controles);
        }

        gestor.registrarOrden(nuevaOrden);
        actualizarTablaYTotal();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Orden registrada exitosamente: " + nuevaOrden.getCodigoOrden());

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.WARNING_MESSAGE);
    }

    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una orden de la tabla primero.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    String codigoOrden = jTable1.getValueAt(fila, 0).toString();
    boolean avanzo = gestor.avanzarEstadoOrden(codigoOrden);

    if (avanzo) {
        actualizarTablaYTotal();
    } else {
        JOptionPane.showMessageDialog(this, "La orden ya se encuentra en LISTO_ENTREGA.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_btnAvanzarActionPerformed

    private void cmbFiltroEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroEstadoActionPerformed
        // TODO add your handling code here:
        actualizarTablaYTotal();
    }//GEN-LAST:event_cmbFiltroEstadoActionPerformed

    private void cmbSistemaOperativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSistemaOperativoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbSistemaOperativoActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmTechRepair().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JCheckBox chkCambioPantalla;
    private javax.swing.JCheckBox chkLaptopGamer;
    private javax.swing.JCheckBox chkLimpeza;
    private javax.swing.JCheckBox chkRespaldo;
    private javax.swing.JCheckBox chkRespuesto;
    private javax.swing.JComboBox<String> cmbFiltroEstado;
    private javax.swing.JComboBox<String> cmbSistemaOperativo;
    private javax.swing.JComboBox<String> cmbTipoEquipo;
    private javax.swing.ButtonGroup grpUrgencias;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JRadioButton rdoGarantia;
    private javax.swing.JRadioButton rdoNormal;
    private javax.swing.JRadioButton rdoPrioritario;
    private javax.swing.JSpinner spnControles;
    private javax.swing.JSpinner spnHoras;
    private javax.swing.JTextField txtFallaReportada;
    private javax.swing.JTextField txtNombreCliente;
    // End of variables declaration//GEN-END:variables
}

