
package vista;

import controlador.DaoProducto;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Producto;

public class VistaProducto extends javax.swing.JFrame {
    private DaoProducto dao;
    public VistaProducto() {
        dao = new DaoProducto();
        listarProductos();
        initComponents();
    }
    
    private void listarProductos() {
        try {
            List<Producto> lista = dao.listarTodos();
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.setColumnIdentifiers(new Object[]{"SKU", "Nombre", "Marca", "Categoria", "Color", "Tamaño", "Peso", "Ubicación"});
            for (Producto p : lista) {
                modelo.addRow(new Object[]{
                        p.getSku(),
                        p.getNombre(),
                        p.getMarca(),
                        p.getCategoria(),
                        p.getColor(),
                        p.getTamano(),
                        p.getPeso(),
                        p.getUbicacionCodAlmacen()
                });
            }
            tblProductos.setModel(modelo);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar productos: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void seleccionarFilaEnTabla(int sku) {
        DefaultTableModel m = (DefaultTableModel) tblProductos.getModel();
        for (int i = 0; i < m.getRowCount(); i++) {
            Object val = m.getValueAt(i, 0);
            if (val != null) {
                try {
                    int v = Integer.parseInt(val.toString());
                    if (v == sku) {
                        tblProductos.setRowSelectionInterval(i, i);
                        tblProductos.scrollRectToVisible(tblProductos.getCellRect(i, 0, true));
                        return;
                    }
                } catch (NumberFormatException ignored) {}
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtProd = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        txtEliSKU = new javax.swing.JTextField();
        btnEliminar = new javax.swing.JButton();
        txtEditSKU = new javax.swing.JTextField();
        btnEditar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo_desk.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 260, 70));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel2.setText("MÓDULO DE PRODUCTOS");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 40, -1, -1));
        jPanel1.add(txtProd, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 160, -1));

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/buscar.png"))); // NOI18N
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 40, -1));
        jPanel1.add(txtEliSKU, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 160, -1));

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/eliminar.png"))); // NOI18N
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 40, -1));
        jPanel1.add(txtEditSKU, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 100, 170, -1));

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

        tblProductos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblProductos);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 1000, 300));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String sSku = txtProd.getText().trim();
        if (sSku.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un SKU para buscar.");
            return;
        }
        int sku;
        try {
            sku = Integer.parseInt(sSku);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "SKU inválido. Debe ser un número entero.");
            return;
        }

        Producto p = dao.obtenerPorSku(sku);
        if (p != null) {
            JOptionPane.showMessageDialog(this, "Producto encontrado:\n" + p);
            seleccionarFilaEnTabla(sku);
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró producto con SKU: " + sku);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String sSku = txtEliSKU.getText().trim();
        if (sSku.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el SKU a eliminar.");
            return;
        }
        int sku;
        try {
            sku = Integer.parseInt(sSku);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "SKU inválido. Debe ser un número entero.");
            return;
        }

        int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar producto con SKU " + sku + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) return;

        boolean ok = dao.eliminar(sku);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
            listarProductos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar (¿existe el SKU?).");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        String sSku = txtEditSKU.getText().trim();
        if (sSku.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese SKU para editar.");
            return;
        }
        int sku;
        try {
            sku = Integer.parseInt(sSku);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "SKU inválido. Debe ser un número entero.");
            return;
        }

        Producto p = dao.obtenerPorSku(sku);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "No se encontró producto con SKU: " + sku);
            return;
        }

        String nombre = (String) JOptionPane.showInputDialog(this, "Nombre:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getNombre());
        if (nombre == null) return;
        String marca = (String) JOptionPane.showInputDialog(this, "Marca:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getMarca());
        if (marca == null) return;
        String categoria = (String) JOptionPane.showInputDialog(this, "Categoría:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getCategoria());
        if (categoria == null) return;
        String color = (String) JOptionPane.showInputDialog(this, "Color:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getColor());
        if (color == null) return;
        String tamano = (String) JOptionPane.showInputDialog(this, "Tamaño:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getTamano());
        if (tamano == null) return;
        String peso = (String) JOptionPane.showInputDialog(this, "Peso:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getPeso());
        if (peso == null) return;
        String ubicacion = (String) JOptionPane.showInputDialog(this, "Ubicación:", "Editar", JOptionPane.PLAIN_MESSAGE, null, null, p.getUbicacionCodAlmacen());
        if (ubicacion == null) return;

        p.setNombre(nombre);
        p.setMarca(marca);
        p.setCategoria(categoria);
        p.setColor(color);
        p.setTamano(tamano);
        p.setPeso(peso);
        p.setUbicacionCodAlmacen(ubicacion);

        boolean ok = dao.actualizar(p);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Producto actualizado.");
            listarProductos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar producto.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            String sSku = JOptionPane.showInputDialog(this, "Ingrese SKU (número entero):");
            if (sSku == null) return;
            sSku = sSku.trim();
            if (sSku.isEmpty()) {
                JOptionPane.showMessageDialog(this, "SKU obligatorio.");
                return;
            }
            int sku;
            try {
                sku = Integer.parseInt(sSku);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "SKU inválido. Debe ser un número entero.");
                return;
            }

            String nombre = JOptionPane.showInputDialog(this, "Ingrese nombre:");
            if (nombre == null) return;
            String marca = JOptionPane.showInputDialog(this, "Ingrese marca:");
            if (marca == null) return;
            String categoria = JOptionPane.showInputDialog(this, "Ingrese categoría:");
            if (categoria == null) return;
            String color = JOptionPane.showInputDialog(this, "Ingrese color:");
            if (color == null) return;
            String tamano = JOptionPane.showInputDialog(this, "Ingrese tamaño:");
            if (tamano == null) return;
            String peso = JOptionPane.showInputDialog(this, "Ingrese peso:");
            if (peso == null) return;
            String ubicacion = JOptionPane.showInputDialog(this, "Ingrese ubicación (cod almacén):");
            if (ubicacion == null) return;

            Producto p = new Producto(sku, nombre, marca, categoria, color, tamano, peso, ubicacion);
            boolean ok = dao.insertar(p);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Producto agregado.");
                listarProductos();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo agregar. Verifique si el SKU ya existe o la BD.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        listarProductos();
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
            java.util.logging.Logger.getLogger(VistaProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaProducto().setVisible(true);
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblProductos;
    private javax.swing.JTextField txtEditSKU;
    private javax.swing.JTextField txtEliSKU;
    private javax.swing.JTextField txtProd;
    // End of variables declaration//GEN-END:variables
}
