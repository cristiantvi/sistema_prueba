package Modelo;

import Util.ConexionBD;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

public class ReportesDAO {

    public void generarReporte(String nombreReporte) {
        try {
            // Conectar a la base de datos
            ConexionBD mysql = new ConexionBD();
            Connection con = mysql.conectar();

            // Cargar el archivo .jasper desde el paquete reportes
            InputStream reporte = getClass().getResourceAsStream("/reportes/" + nombreReporte + ".jasper");
            if (reporte == null) {
                JOptionPane.showMessageDialog(null, "No se encontró el archivo del reporte");
                return;
            }
            // Parámetros del reporte
            HashMap<String, Object> parametros = new HashMap<>();
            parametros.put("TITULO", nombreReporte);
            // Llenar el reporte
            JasperPrint print = JasperFillManager.fillReport(reporte, parametros, con);
            // Mostrar reporte en ventana
            JasperViewer.viewReport(print, false);
            // Elegir ruta para guardar PDF
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar reporte como PDF");
            chooser.setSelectedFile(new java.io.File(nombreReporte + ".pdf"));
            int seleccion = chooser.showSaveDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                String rutaPDF = chooser.getSelectedFile().getAbsolutePath();
                // Exportar a PDF usando JasperExportManager
                JasperExportManager.exportReportToPdfFile(print, rutaPDF);

                JOptionPane.showMessageDialog(null, "PDF guardado en: " + rutaPDF);
            }
        } catch (JRException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + e.getMessage());
        }
    }
}