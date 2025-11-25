package Controlador;

import Modelo.ReportesDAO;
import Vista.VistaReportes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportesControlador implements ActionListener {

    VistaReportes vista;
    ReportesDAO modelo = new ReportesDAO();

    public ReportesControlador(VistaReportes v) {
        this.vista = v;
        
        
        this.vista.btnUsuarios.addActionListener(this);
        /*this.vista.btnVentas.addActionListener(this);
        this.vista.btnCompras.addActionListener(this);
        this.vista.btnInventario.addActionListener(this);
        this.vista.setVisible(true);*/
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnUsuarios) {
            modelo.generarReporte("ReporteUsuarios");
        }/* else if (e.getSource() == vista.btnVentas) {
            modelo.generarReporte("Cherrry");
        } else if (e.getSource() == vista.btnCompras) {
            modelo.generarReporte("Compras");
        } else if (e.getSource() == vista.btnInventario) {
            modelo.generarReporte("Inventario");
        }*/
    }
}
