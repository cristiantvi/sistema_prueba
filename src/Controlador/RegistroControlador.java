package Controlador;

import Modelo.RegistroDAO;
import Modelo.Grupos;
import Vista.VistaResgristo;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class RegistroControlador implements ActionListener {

    private VistaResgristo vista;
    private RegistroDAO dao;

    public RegistroControlador(VistaResgristo vista) {
        this.vista = vista;
        this.dao = new RegistroDAO();
        cargarComboHorarios();
        this.vista.btnGuardar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        //PARA AGREGAR
        if (e.getSource() == vista.btnGuardar) {
            registrarGrupo();

        }
    }

    public void registrarGrupo() {
        String nombre = vista.txtGrupo.getText().trim();
        String horaSeleccionada = (String) vista.getComboHorarios().getSelectedItem();

        if (nombre.isEmpty() || horaSeleccionada == null) {
            JOptionPane.showMessageDialog(null, "Completa todos los campos.");
            return;
        }

        int idHorario = dao.obtenerIdHorarioPorHora(horaSeleccionada);
        if (idHorario == -1) {
            JOptionPane.showMessageDialog(null, "Horario no válido.");
            return;
        }

        Grupos grupo = new Grupos(0, nombre, idHorario);
        boolean exito = dao.registrarGrupo(grupo);

        if (exito) {
            JOptionPane.showMessageDialog(null, "Grupo registrado correctamente.");
            vista.txtGrupo.setText("");
            cargarComboHorarios(); // Actualiza el combo eliminando el horario usado
        } else {
            JOptionPane.showMessageDialog(null, "Error al registrar el grupo.");
        }
    }

    public void cargarComboHorarios() {
        List<String> horarios = dao.obtenerHorariosDisponibles();
        JComboBox<String> combo = vista.getComboHorarios();
        combo.removeAllItems();
        for (String hora : horarios) {
            combo.addItem(hora);
        }
    }

}
