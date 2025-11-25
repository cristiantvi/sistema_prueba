package Controlador;

import Modelo.Usuarios;
import Modelo.UsuariosDAO;
import Util.ConexionBD;
import Vista.VistaUsuarios;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
import java.io.InputStream;
import java.sql.Connection;




public class UsuariosControlador implements ActionListener {
    
    VistaUsuarios vista = new VistaUsuarios();
    Usuarios p = new Usuarios();
    UsuariosDAO control = new UsuariosDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public UsuariosControlador (VistaUsuarios v){
        this.vista=v;
        listar(vista.tabla);
        this.vista.btnListar.addActionListener(this);
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnEditar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnReporte.addActionListener(this);

    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        //PARA LISTAR 
        if (e.getSource() == vista.btnListar) {
            listar(vista.tabla);
        }
        //PARA AGREGAR
        if (e.getSource() == vista.btnGuardar) {
            agregar();
            listar(vista.tabla);
        }
        //PARA EDITAR    
        if (e.getSource() == vista.btnEditar){
            editar();
        }
        //PARA ACTUALIZAR
        if(e.getSource()==vista.btnActualizar){
            actualizar();
            listar(vista.tabla);
        }
        //PARA ELIMINAR
        if(e.getSource()==vista.btnEliminar){
            eliminar();
            listar(vista.tabla);
        }
        //PARA REPORTE
        if (e.getSource() == vista.btnReporte) {
            generarReporteUsuarios();
        }
    }
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Usuarios> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getUsuario();
            object[2] = lista.get(i).getContraseña();
            object[3] = lista.get(i).getCorreo();
            object[4] = lista.get(i).getRol();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }
    
    public void agregar(){
        String usuario = vista.txtUsuario.getText();
        String contraseña = vista.txtContraseña.getText();
        String correo = vista.txtCorreo.getText();
        String rol = vista.cbRol.getSelectedItem().toString();
        
        p.setUsuario(usuario);
        p.setContraseña(contraseña);
        p.setCorreo(correo);
        p.setRol(rol);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Usuario Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");
        }
    }
    
    public void actualizar(){
        int id=Integer.parseInt(vista.txtId.getText());
        String usuario = vista.txtUsuario.getText();
        String contraseña = vista.txtContraseña.getText();
        String correo = vista.txtCorreo.getText();
        String rol = vista.cbRol.getSelectedItem().toString();

        p.setId(id);
        p.setUsuario(usuario);
        p.setContraseña(contraseña);
        p.setCorreo(correo);
        p.setRol(rol);
        
        int r = control.Actualizar(p);
        if (r==1){
            JOptionPane.showMessageDialog(vista,"Usuario actualizado");
        }else{
            JOptionPane.showMessageDialog(vista,"ERROR!!!");
        }
    }
    public void editar(){

        int fila = vista.tabla.getSelectedRow();
        if(fila == -1){
            JOptionPane.showMessageDialog(vista,"Tiene q seleccionar una Fila");
        }else{
            int id=Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
            String usuario=(String)vista.tabla.getValueAt(fila, 1);
            String contraseña=(String)vista.tabla.getValueAt(fila, 2);
            String correo=(String)vista.tabla.getValueAt(fila, 3);
            //para rol
            String rol = vista.tabla.getValueAt(fila, 4).toString();
                
            vista.txtId.setText(""+id);
            vista.txtUsuario.setText(usuario);
            vista.txtContraseña.setText(contraseña);
            vista.txtCorreo.setText(correo);
            //para rol
            vista.cbRol.setSelectedItem(rol);       
            }
    }
    public void eliminar(){
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1){
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
        }else{
            int id = Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
            control.eliminar(id);
            JOptionPane.showMessageDialog(vista, "Usuario eliminado correctamente");                
        }
    }
    
    public void generarReporteUsuarios() {
        try {
            // 1. Crear conexión
            ConexionBD mysql = new ConexionBD();
            Connection con = mysql.conectar();

            // 2. Cargar archivo .jasper desde el paquete reportes
            InputStream reporte = getClass().getResourceAsStream("/reportes/ReporteUsuarios.jasper");
            if (reporte == null) {
                JOptionPane.showMessageDialog(vista, "No se encontró el archivo del reporte");
                return;
            }

            // 3. Parámetros (si tu reporte no los usa, puedes dejarlo vacío)
            java.util.Map<String, Object> parametros = new java.util.HashMap<>();
            parametros.put("TITULO", "Listado de Usuarios");

            // 4. Llenar el reporte
            JasperPrint print = JasperFillManager.fillReport(reporte, parametros, con);

            // 5. Mostrar reporte
            JasperViewer.viewReport(print, false);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(vista, "Error al generar el reporte: " + e.getMessage());
        }
    }
}
