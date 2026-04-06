package matrices;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Dimension;
import java.awt.DisplayMode;
import java.awt.Font;
import java.awt.EventQueue;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import javax.swing.UIManager;

public class Matrices {

    public static void main(String[] args) {

        // ── 1. DPI awareness — debe ir ANTES de cualquier cosa de AWT/Swing ──
        System.setProperty("sun.java2d.uiScale.enabled", "true");
        // Detecta el DPI real del sistema y escala acordemente
        GraphicsDevice gd = GraphicsEnvironment
            .getLocalGraphicsEnvironment()
            .getDefaultScreenDevice();
        DisplayMode dm = gd.getDisplayMode();
        int dpi = Toolkit.getDefaultToolkit().getScreenResolution();
        double escalaDetectada = dpi / 96.0; // 96 DPI = 100%, 192 DPI = 200%
        System.setProperty("sun.java2d.uiScale", String.valueOf(escalaDetectada));
        System.setProperty("awt.useSystemAAFontSettings", "lcd");
        System.setProperty("swing.aatext", "true");
        System.setProperty("sun.java2d.xrender", "true");

        // ── 2. Tema y fuente global ───────────────────────────────────────────
        try {
            FlatDarkLaf.setup();

            // Fuente escalada según resolución de pantalla
            int tamFuente = calcularTamFuente();
            UIManager.put("defaultFont",          new Font("Segoe UI", Font.PLAIN,  tamFuente));
            UIManager.put("Button.font",           new Font("Segoe UI", Font.BOLD,   tamFuente));
            UIManager.put("Label.font",            new Font("Segoe UI", Font.PLAIN,  tamFuente));
            UIManager.put("TextField.font",        new Font("Segoe UI", Font.PLAIN,  tamFuente));
            UIManager.put("TextArea.font",         new Font("Consolas",  Font.PLAIN,  tamFuente));
            UIManager.put("OptionPane.messageFont",new Font("Segoe UI", Font.PLAIN,  tamFuente));

        } catch (Exception ex) {
            System.err.println("No se pudo iniciar el tema: " + ex.getMessage());
        }

        // ── 3. Abrir ventana principal ────────────────────────────────────────
        EventQueue.invokeLater(() -> {
            new seleccionar_matrices().setVisible(true);
        });
    }

    // ── Calcula tamaño de fuente según resolución ─────────────────────────────
    private static int calcularTamFuente() {
        int alto = Toolkit.getDefaultToolkit().getScreenSize().height;
        if (alto >= 2160) return 18;   // 4K
        if (alto >= 1440) return 16;   // 2K / 1440p
        if (alto >= 1080) return 14;   // Full HD
        return 13;                     // HD o menor
    }

    /**
     * Escala un tamaño base (diseñado para 1080p) a la resolución actual.
     * Úsalo en cada ventana: Dimension d = Matrices.escalar(460, 440);
     *                         setSize(d.width, d.height);
     * @param anchoBase
     * @param altoBase
     * @return 
     */
    public static Dimension escalar(int anchoBase, int altoBase) {
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        double escala = Math.min(
            pantalla.width  / 1920.0,
            pantalla.height / 1080.0
        );
        // Límites: nunca menor al 80% ni mayor al 175% del tamaño base
        escala = Math.max(0.8, Math.min(1.75, escala));
        return new Dimension(
            (int)(anchoBase * escala),
            (int)(altoBase  * escala)
        );
    }
    public static int escalarInt(int valor) {
    Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
    double escala = Math.min(
        pantalla.width  / 1920.0,
        pantalla.height / 1080.0
    );
    escala = Math.max(0.8, Math.min(1.75, escala));
    return (int)(valor * escala);
}
}