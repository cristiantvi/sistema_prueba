package Vista;

import Controlador.LoginControlador;
import Controlador.ReportesControlador;
import Controlador.UsuariosControlador;
import Modelo.Usuarios;
import Util.ImagenUtil;

public class VistaMenu extends javax.swing.JFrame {
    //creado un usuario logeado
    static  Usuarios usuario;

    public VistaMenu(Usuarios usuario) {
          initComponents();
          this.usuario = usuario;
          
          //llamanddo al metodo que elige que mostrar
          configurarMenuPorRol();

          
          
          
        //para dar escala 30x30 a los iconos
        mInicio.setIcon(ImagenUtil.obtenerIcono50x50("src/Imagenes/icon-inicio.png"));
        mGestionUsuarios.setIcon(ImagenUtil.obtenerIcono50x50("src/Imagenes/icon-usuarios.png"));
        mGestionVentas.setIcon(ImagenUtil.obtenerIcono50x50("src/Imagenes/icon-ventas.png"));
        mReportes.setIcon(ImagenUtil.obtenerIcono50x50("src/Imagenes/icon-reportes.png"));
        mCerrarSesion.setIcon(ImagenUtil.obtenerIcono50x50("src/Imagenes/icon-cerrar-sesion.png"));

    }
    
    private void configurarMenuPorRol() {
        String rol = usuario.getRol();

        // se oculta todo
        mGestionUsuarios.setVisible(false);
        mGestionVentas.setVisible(false);
        mReportes.setVisible(false);

        // se muestra segun el rol
        switch (rol) {
            case "Administrador":
                mGestionUsuarios.setVisible(true);
                mGestionVentas.setVisible(true);
                mReportes.setVisible(true);
                break;
            case "Vendedor":
                mGestionVentas.setVisible(true);
                break;
            case "Cliente":
                mReportes.setVisible(true);
                break;
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        jMenuBar1 = new javax.swing.JMenuBar();
        mInicio = new javax.swing.JMenu();
        mGestionUsuarios = new javax.swing.JMenu();
        mGestionVentas = new javax.swing.JMenu();
        mReportes = new javax.swing.JMenu();
        mCerrarSesion = new javax.swing.JMenu();

        jMenu3.setText("File");
        jMenuBar2.add(jMenu3);

        jMenu4.setText("Edit");
        jMenuBar2.add(jMenu4);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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
            .addGap(0, 1080, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 689, Short.MAX_VALUE)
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
        this.dispose();
    }//GEN-LAST:event_mGestionUsuariosMenuSelected

    private void mCerrarSesionMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mCerrarSesionMenuSelected
        VistaLogin v = new VistaLogin();
        LoginControlador c = new LoginControlador(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_mCerrarSesionMenuSelected

    private void mGestionVentasMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mGestionVentasMenuSelected
        VistaVentas v = new VistaVentas();
        //VentasControlador c = new VentasControlador(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
        this.dispose();    }//GEN-LAST:event_mGestionVentasMenuSelected

    private void mReportesMenuSelected(javax.swing.event.MenuEvent evt) {//GEN-FIRST:event_mReportesMenuSelected
    VistaReportes v = new VistaReportes();
    ReportesControlador c = new ReportesControlador(v); 
    this.dispose();     
    }//GEN-LAST:event_mReportesMenuSelected


    public static void main(String args[]) {
        /*VistaMenu vm = new VistaMenu();
        vm.setVisible(true);*/
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    public javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenu mCerrarSesion;
    private javax.swing.JMenu mGestionUsuarios;
    private javax.swing.JMenu mGestionVentas;
    public javax.swing.JMenu mInicio;
    private javax.swing.JMenu mReportes;
    // End of variables declaration//GEN-END:variables
}
