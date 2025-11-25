package Controlador;
//hola es la rama 2
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Modelo.LoginDAO;
import Modelo.Usuarios;
import Util.Validaciones;
import Vista.VistaMenu;
import Vista.VistaLogin;
import javax.swing.JOptionPane;

public class LoginControlador implements ActionListener{
      
    VistaLogin vista = new VistaLogin();
    LoginDAO dao = new LoginDAO();

    public LoginControlador(VistaLogin vista) {
        this.vista = vista;
        this.dao = new LoginDAO();
        this.vista.btnLogin.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        
        if (e.getSource() == vista.btnLogin) {
            String usuario = vista.txtUsuario.getText();
            String contraseña = new String(vista.txtContraseña.getPassword());
            
         //VALIDACIONES   
         if (!Validaciones.validarCampoVacio(usuario, "El usuario no puede estar vacío")) {
            return;
        }
                                       
            Usuarios u = dao.login(usuario, contraseña);
            
            if (u != null) {
                VistaMenu v = new VistaMenu(u);
                v.setVisible(true);
                v.setLocationRelativeTo(v);
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos");
            }
        }
    }
}
