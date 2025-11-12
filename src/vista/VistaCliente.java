
package vista;

import controlador.DaoCliente;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;

public class VistaCliente extends javax.swing.JFrame {
    private DaoCliente dao;
    public VistaCliente() {
        dao = new DaoCliente();
        initComponents();
    }
    
    private void listarClientes() {
        try {
            List<Cliente> lista = dao.listarTodos();
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.setColumnIdentifiers(new Object[]{"DNI", "Nombre", "Apellido", "Correo", "Estado"});
            for (Cliente c : lista) {
                modelo.addRow(new Object[]{c.getDni(), c.getNombre(), c.getApellido(), c.getCorreo(), c.getEstado()});
            }
            tblClientes.setModel(modelo);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar clientes: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void seleccionarFilaEnTabla(String dni) {
        DefaultTableModel m = (DefaultTableModel) tblClientes.getModel();
        for (int i = 0; i < m.getRowCount(); i++) {
            Object val = m.getValueAt(i, 0);
            if (val != null && dni.equals(val.toString())) {
                tblClientes.setRowSelectionInterval(i, i);
                // desplazar la tabla a la fila seleccionada
                tblClientes.scrollRectToVisible(tblClientes.getCellRect(i, 0, true));
                return;
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDNI = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        txtEliDNI = new javax.swing.JTextField();
        btnEliminar = new javax.swing.JButton();
        txtEditDNI = new javax.swing.JTextField();
        btnEditar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo_desk.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 260, 70));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel2.setText("MÓDULO DE CLIENTES");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 40, -1, -1));
        jPanel1.add(txtDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 160, -1));

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/buscar.png"))); // NOI18N
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 40, -1));

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblClientes);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 1010, 310));
        jPanel1.add(txtEliDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 160, -1));

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/eliminar.png"))); // NOI18N
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 40, -1));
        jPanel1.add(txtEditDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 100, 170, -1));

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/edit.png"))); // NOI18N
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 100, 40, -1));

        jButton1.setText("SALIR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 460, -1, -1));

        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/actualizar.png"))); // NOI18N
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 100, 30, -1));

        btnAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/agregar.png"))); // NOI18N
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel1.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 100, 30, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String dni = txtDNI.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un DNI para buscar.");
            return;
        }
        Cliente c = dao.obtenerPorDni(dni);
        if (c != null) {
            JOptionPane.showMessageDialog(this, "Cliente encontrado:\n" + c);
            seleccionarFilaEnTabla(dni);
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró cliente con DNI: " + dni);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String dni = txtEliDNI.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el DNI a eliminar.");
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar cliente con DNI " + dni + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) return;

        boolean ok = dao.eliminar(dni);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
            listarClientes();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar (¿existe el DNI?).");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        String dni = txtEditDNI.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese DNI para editar.");
            return;
        }
        Cliente c = dao.obtenerPorDni(dni);
        if (c == null) {
            JOptionPane.showMessageDialog(this, "No se encontró cliente con DNI: " + dni);
            return;
        }

        String nombre = (String) JOptionPane.showInputDialog(this, "Nombre:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, c.getNombre());
        if (nombre == null) return;
        String apellido = (String) JOptionPane.showInputDialog(this, "Apellido:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, c.getApellido());
        if (apellido == null) return;
        String correo = (String) JOptionPane.showInputDialog(this, "Correo:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, c.getCorreo());
        if (correo == null) return;
        String clave = (String) JOptionPane.showInputDialog(this, "Clave:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, c.getClave());
        if (clave == null) return;
        String estado = (String) JOptionPane.showInputDialog(this, "Estado:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, c.getEstado());
        if (estado == null) return;

        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setCorreo(correo);
        c.setClave(clave);
        c.setEstado(estado);

        boolean ok = dao.actualizar(c);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Cliente actualizado.");
            listarClientes();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar cliente.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            String dni = JOptionPane.showInputDialog(this, "Ingrese DNI (8 chars):");
            if (dni == null) return;
            dni = dni.trim();
            if (dni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "DNI obligatorio.");
                return;
            }

            String nombre = JOptionPane.showInputDialog(this, "Ingrese nombre:");
            if (nombre == null) return;
            String apellido = JOptionPane.showInputDialog(this, "Ingrese apellido:");
            if (apellido == null) return;
            String correo = JOptionPane.showInputDialog(this, "Ingrese correo:");
            if (correo == null) return;
            String clave = JOptionPane.showInputDialog(this, "Ingrese clave:");
            if (clave == null) return;
            String estado = JOptionPane.showInputDialog(this, "Ingrese estado (Activo/Inactivo):");
            if (estado == null) return;

            Cliente c = new Cliente(dni, nombre, apellido, correo, clave, estado);
            boolean ok = dao.insertar(c);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Cliente agregado.");
                listarClientes();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo agregar. Verifique si el DNI ya existe o la BD.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        listarClientes();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(VistaCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtEditDNI;
    private javax.swing.JTextField txtEliDNI;
    // End of variables declaration//GEN-END:variables
}
