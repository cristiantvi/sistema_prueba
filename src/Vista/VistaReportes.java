package Vista;

import Controlador.LoginControlador;
import Controlador.UsuariosControlador;
import Controlador.ReportesControlador;

public class VistaReportes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VistaReportes.class.getName());

    public VistaReportes() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnUsuarios = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnInventario = new javax.swing.JButton();
        btnCompras = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        mInicio = new javax.swing.JMenu();
        mGestionUsuarios = new javax.swing.JMenu();
        mGestionVentas = new javax.swing.JMenu();
        mReportes = new javax.swing.JMenu();
        mCerrarSesion = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnUsuarios.setText("USUARIOS");

        btnVentas.setText("VENTAS");

        btnInventario.setText("INVENTARIO");

        btnCompras.setText("COMPRAS");

        mInicio.setText("INICIO");
        mInicio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mInicio.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                mInicioMenuSelected(evt);
            }
        });
        jMenuBar1.add(mInicio);

        mGestionUsuarios.setText("GESTIONAR USUARIOS");
        mGestionUsuarios.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mGestionUsuarios.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                mGestionUsuariosMenuSelected(evt);
            }
        });
        jMenuBar1.add(mGestionUsuarios);

        mGestionVentas.setText("GESTION DE VENTAS");
        mGestionVentas.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mGestionVentas.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                mGestionVentasMenuSelected(evt);
            }
        });
        jMenuBar1.add(mGestionVentas);

        mReportes.setText("REPORTES");
        mReportes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mReportes.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                mReportesMenuSelected(evt);
            }
        });
        jMenuBar1.add(mReportes);

        mCerrarSesion.setText("CERRAR SESION");
        mCerrarSesion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mCerrarSesion.addMenuListener(new javax.swing.event.MenuListener() {
            public void menuCanceled(javax.swing.event.MenuEvent evt) {
            }
            public void menuDeselected(javax.swing.event.MenuEvent evt) {
            }
            public void menuSelected(javax.swing.event.MenuEvent evt) {
                mCerrarSesionMenuSelected(evt);
            }
        });
        jMenuBar1.add(mCerrarSesion);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnVentas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCompras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnInventario, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE))
                .addContainerGap(698, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(btnUsuarios)
                .addGap(26, 26, 26)
                .addComponent(btnVentas)
                .addGap(26, 26, 26)
                .addComponent(btnCompras)
                .addGap(32, 32, 32)
                .addComponent(btnInventario)
                .addContainerGap(161, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mInicioMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mInicioMenuSelected
        VistaMenu v = new VistaMenu(VistaMenu.usuario);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_mInicioMenuSelected

    private void mGestionUsuariosMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mGestionUsuariosMenuSelected
        VistaUsuarios v = new VistaUsuarios();
        UsuariosControlador c = new UsuariosControlador(v);
        v.setVisible(true);
        //v.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_mGestionUsuariosMenuSelected

    private void mGestionVentasMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mGestionVentasMenuSelected
        VistaVentas v = new VistaVentas();
        //VentasControlador c = new VentasControlador(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }//GEN-LAST:event_mGestionVentasMenuSelected

    private void mReportesMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mReportesMenuSelected
        VistaReportes v = new VistaReportes();
        //ReportesControlador c = new ReportesControlador(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_mReportesMenuSelected

    private void mCerrarSesionMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mCerrarSesionMenuSelected
        VistaLogin v = new VistaLogin();
        LoginControlador c = new LoginControlador(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_mCerrarSesionMenuSelected

    public static void main(String args[]) {
      

    VistaReportes vista = new VistaReportes();
    new ReportesControlador(vista);
    vista.setVisible(true);
    vista.setLocationRelativeTo(null);

    
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCompras;
    public javax.swing.JButton btnInventario;
    public javax.swing.JButton btnUsuarios;
    public javax.swing.JButton btnVentas;
    public javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu mCerrarSesion;
    private javax.swing.JMenu mGestionUsuarios;
    private javax.swing.JMenu mGestionVentas;
    public javax.swing.JMenu mInicio;
    private javax.swing.JMenu mReportes;
    // End of variables declaration//GEN-END:variables
}
