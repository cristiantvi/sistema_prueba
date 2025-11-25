package Util;

import javax.swing.JOptionPane;

public class Validaciones {
    
    //VALIDAR UN SOLO CAMPO VACIO
    public static boolean validarCampoVacio(String valor, String mensaje) {
        if (valor == null || valor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    //VALIDAR LONGITUD DE UN CAMPO
    public static boolean validarLongitudCampo(String valor, int min, String mensaje) {
        if (valor == null || valor.length() < min) {
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    //VALIDA TODOS LOS CAMPOS DE UN FORMULARIO
    public static boolean validarCamposVacios(String[] valores, String mensaje) {
        for (String valor : valores) {
            if (valor == null || valor.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, mensaje);
                return false;
            }
        }
        return true;
    }
    // VALIDAR SI ES UN CORREO ELECTRONICO
    public static boolean validarCorreo(String correo) {
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!correo.matches(regex)) {
            JOptionPane.showMessageDialog(null, "Correo electrónico no válido.");
            return false;
        }
        return true;
    }
    // VALIDAR QUE SEA SOLO LETRAS
    public static boolean validarSoloLetras(String texto, String campo) {
        if (!texto.matches("[a-zA-Z]+")) {
            JOptionPane.showMessageDialog(null, campo + " solo puede contener letras.");
            return false;
        }
        return true;
    }
    // VALIDAD QUE SOLO SEAN NUMEROS
    public static boolean validarSoloNumeros(String texto, String campo) {
        if (!texto.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, campo + " solo puede contener números.");
            return false;
        }
        return true;
    }
    // VALIDA EL COMBOBOX
    public static boolean validarComboBox(String rol, String mensaje) {
        if (rol == null || rol.equals("Seleccione una opcion")) {
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
}