package Util;

import javax.swing.ImageIcon;
import java.awt.Image;

public class ImagenUtil {

    public static ImageIcon obtenerIcono50x50(String ruta) {
        ImageIcon iconoOriginal = new ImageIcon(ruta);
        Image img = iconoOriginal.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
}
