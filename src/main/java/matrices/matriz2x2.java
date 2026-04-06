package matrices;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
package matrices;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Rediseño moderno de frm_matrices
 * - Misma paleta que seleccionar_matrices
 * - Resultados en JDialog animado en lugar de JTextArea
 * - Toda la lógica original intacta
 */
public class matriz2x2 extends JFrame {

    // ── Paleta (misma que seleccionar_matrices) ──────────────────────────────
    static final Color C_FONDO        = new Color(13, 13, 25);
    static final Color C_ACENTO       = new Color(99, 102, 241);
    static final Color C_ACENTO_HOVER = new Color(124, 127, 255);
    static final Color C_TEXTO        = new Color(236, 237, 255);
    static final Color C_TEXTO_SUAVE  = new Color(148, 150, 200);
    static final Color C_BORDE        = new Color(55, 55, 90);
    static final Color C_INPUT_BG     = new Color(18, 18, 35);
    static final Color C_VERDE        = new Color(52, 211, 153);
    static final Color C_ROJO         = new Color(248, 113, 113);

    funciones fx = new funciones();

    // Campos del formulario
    private CampoModerno txt_11, txt_12, txt_21, txt_22;
    private CampoModerno txt_solX1, txt_solX2;
    private CampoModerno txt_maxX1, txt_maxX2;

    // Historial acumulado de resultados
    private final StringBuilder historial = new StringBuilder();

    public matriz2x2() {
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Matrices 2×2");
        setResizable(false);
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 0));
        setContentPane(root);
        new FrameMover(this, root);

        // ── Barra superior ───────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 0, 16));
        
        JPanel SUBtopBar = new JPanel(new BorderLayout());
        SUBtopBar.setOpaque(false);
        SUBtopBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 0, 16));

        JLabel titulo = new JLabel("Matrices  2×2");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(16)));
        titulo.setForeground(C_TEXTO);

        JLabel subtitulo = new JLabel("  ·  Cramer ");
        subtitulo.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(13)));
        subtitulo.setForeground(C_TEXTO_SUAVE);

        JPanel tituloPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tituloPanel.setOpaque(false);
        tituloPanel.add(titulo);
        tituloPanel.add(subtitulo);

        JButton btnCerrar = new BotonIcono("X");
        btnCerrar.addActionListener(e -> System.exit(0));

        topBar.add(tituloPanel, BorderLayout.WEST);
        topBar.add(btnCerrar, BorderLayout.EAST);
        topBar.add(SUBtopBar, BorderLayout.SOUTH);
        root.add(topBar, BorderLayout.NORTH);

        // ── Contenido central (Rediseñado con GridBagLayout) ─────────────────
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(0, 3, 0, 3));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8); // Espaciado entre elementos
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- BOTÓN REGRESAR (Arriba a la izquierda) ---
       JPanel Regresar = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
        Regresar.setOpaque(false);
        BotonMatriz btnRegresar = new BotonMatriz("Regresar", "Menu de seleccion");
        SUBtopBar.add(btnRegresar, BorderLayout.WEST);

        // --- FILA 1 DE LA MATRIZ ---
        gbc.gridwidth = 1; gbc.gridy = 1;
        txt_11 = new CampoModerno(""); txt_11.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 0; centro.add(txt_11, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        
        txt_12 = new CampoModerno(""); txt_12.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 2; centro.add(txt_12, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        
        gbc.gridx = 4; centro.add(labelX("="), gbc);
        
        txt_solX1 = new CampoModerno(""); txt_solX1.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 5; centro.add(txt_solX1, gbc);

        // --- FILA 2 DE LA MATRIZ ---
        gbc.gridy = 2;
        txt_21 = new CampoModerno(""); txt_21.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 0; centro.add(txt_21, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        
        txt_22 = new CampoModerno(""); txt_22.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 2; centro.add(txt_22, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        
        gbc.gridx = 4; centro.add(labelX("="), gbc);
        
        txt_solX2 = new CampoModerno(""); txt_solX2.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 5; centro.add(txt_solX2, gbc);

        // --- SECCIÓN MAXIMIZAR ---
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 8, 8, 8); // Más espacio arriba
        centro.add(etiquetaSeccion("Maximizar"), gbc);

        gbc.gridy = 4; gbc.gridwidth = 1; gbc.insets = new Insets(8, 8, 8, 8);
        txt_maxX1 = new CampoModerno(""); txt_maxX1.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 0; centro.add(txt_maxX1, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        
        txt_maxX2 = new CampoModerno(""); txt_maxX2.setPreferredSize(new Dimension(Matrices.escalarInt(60), Matrices.escalarInt(60)));
        gbc.gridx = 2; centro.add(txt_maxX2, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);

        // --- BOTONES INFERIORES ---
        gbc.gridy = 5; gbc.insets = new Insets(30, 8, 10, 8);
        BotonMatriz btnNuevo = new BotonMatriz("Nuevo","Nuevo");
        gbc.gridx = 0; gbc.gridwidth = 2;
        centro.add(btnNuevo, gbc);

        BotonMatriz btnResultado = new BotonMatriz("Resultado", "Resultado");
        gbc.gridx = 4; gbc.gridwidth = 2;
        centro.add(btnResultado, gbc);

        root.add(centro, BorderLayout.CENTER);
        
        btnResultado.addActionListener(e -> calcular());
        btnNuevo.addActionListener(e -> limpiar());
        btnRegresar.addActionListener(e -> {
            seleccionar_matrices abrir = new seleccionar_matrices();
            abrir.setVisible(true);
            dispose();
        });

        root.add(centro, BorderLayout.CENTER);

        Dimension d = Matrices.escalar(460, 440);
        setSize(d.width, d.height);
        setLocationRelativeTo(null);

        // Fade-in
        setOpacity(0f);
        Timer fadeIn = new Timer(5, null);
        final float[] op = {0f};
        fadeIn.addActionListener(e -> {
            op[0] += 0.07f;
            if (op[0] >= 1f) { op[0] = 1f; fadeIn.stop(); }
            setOpacity(op[0]);
        });
        fadeIn.start();
    }

    // ── Lógica ───────────────────────────────────────────────────────────────

    private void calcular() {
        try {
            double a1  = Double.parseDouble(txt_11.getText());
            double a2  = Double.parseDouble(txt_12.getText());
            double b1  = Double.parseDouble(txt_21.getText());
            double b2  = Double.parseDouble(txt_22.getText());
            double sol1 = Double.parseDouble(txt_solX1.getText());
            double sol2 = Double.parseDouble(txt_solX2.getText());
            double max1 = Double.parseDouble(txt_maxX1.getText());
            double max2 = Double.parseDouble(txt_maxX2.getText());

            String resultado = fx.obtenerResultadoCramer2x2(a1, b1, a2, b2, max1, max2, sol1, sol2);
            historial.append(resultado).append("\n\n─────────────────────────────────\n\n");

            mostrarResultados(resultado);

        } catch (NumberFormatException ex) {
            mostrarError("Ingresa valores numericos validos.");
        }
    }

    private void limpiar() {
        txt_11.setText(""); txt_12.setText("");
        txt_21.setText(""); txt_22.setText("");
        txt_solX1.setText(""); txt_solX2.setText("");
        txt_maxX1.setText(""); txt_maxX2.setText("");
    }

    // ── Ventana de resultados (JDialog moderno) ───────────────────────────────

    private void mostrarResultados(String texto) {
        JDialog dialog = new JDialog(this, "Resultado", true);
        dialog.setUndecorated(true);
        dialog.setSize(Matrices.escalarInt(400), Matrices.escalarInt(400));
        dialog.setLocationRelativeTo(this);
        dialog.setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 1));
        dialog.setContentPane(root);
        new FrameMover(dialog, root);

        // Barra superior del dialog
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 16));

        JLabel tit = new JLabel("Resultado  ·  2×2");
        tit.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(15)));
        tit.setForeground(C_VERDE);

        JButton cerrar = new BotonIcono("X");
        cerrar.addActionListener(e -> dialog.dispose());

        topBar.add(tit, BorderLayout.WEST);
        topBar.add(cerrar, BorderLayout.EAST);
        root.add(topBar, BorderLayout.NORTH);

        // Área de texto del resultado
        JTextArea area = new JTextArea(texto);
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, Matrices.escalarInt(15)));
        area.setForeground(C_TEXTO);
        area.setBackground(C_FONDO);
        area.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(C_BORDE, 1));
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getViewport().setBackground(C_INPUT_BG);

        JPanel scrollWrapper = new JPanel(new BorderLayout());
        scrollWrapper.setOpaque(false);
        scrollWrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 16, 20));
        scrollWrapper.add(scroll);
        root.add(scrollWrapper, BorderLayout.CENTER);

        // Botones del dialog
        JPanel botones = new JPanel(new GridLayout(1, 2, 12, 0));
        botones.setOpaque(false);
        botones.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        BotonAccion btnHistorial = new BotonAccion("Ver historial", new Color(40,40,70), new Color(55,55,95));
        BotonAccion btnCerrarBtn = new BotonAccion("Cerrar", C_ACENTO, C_ACENTO_HOVER);

        btnHistorial.addActionListener(e -> {
            dialog.dispose();
            mostrarHistorial();
        });
        btnCerrarBtn.addActionListener(e -> dialog.dispose());

        botones.add(btnHistorial);
        botones.add(btnCerrarBtn);
        root.add(botones, BorderLayout.SOUTH);

        // Fade-in del dialog
        dialog.setOpacity(0f);
        Timer fade = new Timer(16, null);
        final float[] op = {0f};
        fade.addActionListener(e -> {
            op[0] += 0.08f;
            if (op[0] >= 1f) { op[0] = 1f; fade.stop(); }
            dialog.setOpacity(op[0]);
        });
        fade.start();

        dialog.pack(); // Ajusta el tamaño al texto
        dialog.setSize(dialog.getWidth() + 50, dialog.getHeight() + 20); // Un pequeño margen de seguridad
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void mostrarHistorial() {
        JDialog dialog = new JDialog(this, "Historial", true);
        dialog.setUndecorated(true);
        dialog.setSize(Matrices.escalarInt(480), Matrices.escalarInt(460));
        dialog.setLocationRelativeTo(this);
        dialog.setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 1));
        dialog.setContentPane(root);
        new FrameMover(dialog, root);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 16));

        JLabel tit = new JLabel("Historial de cálculos");
        tit.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(15)));
        tit.setForeground(C_ACENTO);

        JButton cerrar = new BotonIcono("X");
        cerrar.addActionListener(e -> dialog.dispose());

        topBar.add(tit, BorderLayout.WEST);
        topBar.add(cerrar, BorderLayout.EAST);
        root.add(topBar, BorderLayout.NORTH);

        JTextArea area = new JTextArea(historial.toString());
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, Matrices.escalarInt(12)));
        area.setForeground(C_TEXTO);
        area.setBackground(C_FONDO);
        area.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(C_BORDE, 1));
        scroll.getViewport().setBackground(C_INPUT_BG);

        JPanel scrollWrapper = new JPanel(new BorderLayout());
        scrollWrapper.setOpaque(false);
        scrollWrapper.setBorder(BorderFactory.createEmptyBorder(0, 20, 16, 20));
        scrollWrapper.add(scroll);
        root.add(scrollWrapper, BorderLayout.CENTER);

        JPanel botones = new JPanel(new GridLayout(1, 2, 12, 0));
        botones.setOpaque(false);
        botones.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        BotonAccion btnLimpiarHist = new BotonAccion("Limpiar historial", new Color(80,30,30), new Color(100,40,40));
        BotonAccion btnCerrarBtn   = new BotonAccion("Cerrar", C_ACENTO, C_ACENTO_HOVER);

        btnLimpiarHist.addActionListener(e -> {
            historial.setLength(0);
            dialog.dispose();
        });
        btnCerrarBtn.addActionListener(e -> dialog.dispose());

        botones.add(btnLimpiarHist);
        botones.add(btnCerrarBtn);
        root.add(botones, BorderLayout.SOUTH);

        dialog.setOpacity(0f);
        Timer fade = new Timer(16, null);
        final float[] op = {0f};
        fade.addActionListener(e -> {
            op[0] += 0.08f;
            if (op[0] >= 1f) { op[0] = 1f; fade.stop(); }
            dialog.setOpacity(op[0]);
        });
        fade.start();
        dialog.pack(); // Ajusta el tamaño al texto
        dialog.setSize(dialog.getWidth() + 50, dialog.getHeight() + 20); // Un pequeño margen de seguridad
        dialog.setLocationRelativeTo(this);
        
        dialog.setVisible(true);
    }

    private void mostrarError(String msg) {
        JDialog dialog = new JDialog(this, "Error", true);
        dialog.setUndecorated(false);
        dialog.setSize(Matrices.escalarInt(380), Matrices.escalarInt(160));
        dialog.setLocationRelativeTo(this);
        dialog.setUndecorated(true);
        dialog.setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(new Color(120, 40, 40), 1));
        dialog.setContentPane(root);

        JLabel icono = new JLabel(msg, SwingConstants.CENTER);
        icono.setFont(new Font("Segoe UI", Font.PLAIN, Matrices.escalarInt(13)));
        icono.setForeground(C_ROJO);
        icono.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));
        root.add(icono, BorderLayout.CENTER);

        JPanel bot = new JPanel();
        bot.setOpaque(false);
        bot.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        BotonAccion ok = new BotonAccion("Entendido", new Color(100,30,30), new Color(140,40,40));
        ok.setPreferredSize(new Dimension(Matrices.escalarInt(120), Matrices.escalarInt(36)));
        ok.addActionListener(e -> dialog.dispose());
        bot.add(ok);
        root.add(bot, BorderLayout.SOUTH);
        
        Dimension d = Matrices.escalar(460, 440);
        setSize(d.width, d.height);
        dialog.setVisible(true);
    }

    // ── Helpers de UI ────────────────────────────────────────────────────────

    private JLabel etiquetaSeccion(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(11)));
        lbl.setForeground(C_ACENTO);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JLabel labelX(String texto) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(13)));
        lbl.setForeground(C_TEXTO_SUAVE);
        return lbl;
    }

    // ════════════════════════════════════════════════════════════════════════
    // Componentes internos (reutilizables)
    // ════════════════════════════════════════════════════════════════════════

    static class PanelFondo extends JPanel {
        PanelFondo() { setOpaque(true); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(C_FONDO);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(),24,24);
            RadialGradientPaint glow = new RadialGradientPaint(
                getWidth() / 2f, getHeight() / 2f, getWidth() * 0.6f,
                new float[]{0f, 1f},
                new Color[]{new Color(50, 40, 100, 50), new Color(0,0,0,0)}
            );
            g2.setPaint(glow);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    /** Campo de texto con estilo oscuro y placeholder */
    static class CampoModerno extends JTextField {
        private final String placeholder;
        CampoModerno(String placeholder) {
            this.placeholder = placeholder;
            setOpaque(true);
            setBackground(new Color(18, 18, 35));
            setForeground(C_TEXTO);
            setCaretColor(C_ACENTO);
            setFont(new Font("Segoe UI", Font.PLAIN, Matrices.escalarInt(14)));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_BORDE, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
            ));
            setHorizontalAlignment(JTextField.CENTER);
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setFont(getFont().deriveFont(Font.ITALIC));
                g2.setColor(new Color(80, 82, 120));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(placeholder)) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(placeholder, x, y);
                g2.dispose();
            }
        }
    }

    /** Botón de acción con color personalizable y hover animado */
    static class BotonAccion extends JButton {
        private final Color base, hover;
        private boolean hovered = false;
        BotonAccion(String texto, Color base, Color hover) {
            super(texto);
            this.base = base; this.hover = hover;
            setContentAreaFilled(false); setBorderPainted(false); setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(12)));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override
                public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hovered ? hover : base);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            g2.setColor(C_BORDE);
            g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
            super.paintComponent(g);
            g2.dispose();
        }

    }

    static class BotonIcono extends JButton {
        private boolean hovered = false;
        BotonIcono(String texto) {
            super(texto);
            setContentAreaFilled(false); setBorderPainted(false); setFocusPainted(false);
            setForeground(new Color(100, 102, 150));
            setFont(new Font("Segoe UI", Font.PLAIN, Matrices.escalarInt(12)));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(Matrices.escalarInt(28), Matrices.escalarInt(28)));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override
                public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            if (hovered) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 80, 80, 40));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                setForeground(new Color(255, 100, 100));
                g2.dispose();
            } else { setForeground(new Color(100, 102, 150)); }
            super.paintComponent(g);
        }
    }

    static class FrameMover extends MouseAdapter {
        private final Window frame; private Point inicio;
        FrameMover(Window frame, JComponent comp) {
            this.frame = frame;
            comp.addMouseListener(this); comp.addMouseMotionListener(this);
        }
        @Override
        public void mousePressed(MouseEvent e)  { inicio = e.getPoint(); }
        @Override
        public void mouseDragged(MouseEvent e) {
            Point pos = frame.getLocation();
            frame.setLocation(pos.x + e.getX() - inicio.x, pos.y + e.getY() - inicio.y);
        }
    }

    public static void main(String[] args) {
        try { com.formdev.flatlaf.FlatDarkLaf.setup(); } catch (Exception ignored) {}
        EventQueue.invokeLater(() -> new matriz2x2().setVisible(true));
    }
    
    private static class BotonMatriz extends JButton {
        private boolean hovered = false;
        private float glowAlpha = 0f;
        private Timer glowTimer;

        BotonMatriz(String label, String tooltip) {
            super(label);
            setToolTipText(tooltip);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(15)));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setMaximumSize(new Dimension(Matrices.escalarInt(50), Matrices.escalarInt(20)));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    animarGlow(true);
                }
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    animarGlow(false);
                }
            });
        }

        private void animarGlow(boolean entrar) {
            if (glowTimer != null) glowTimer.stop();
            glowTimer = new Timer(16, null);
            glowTimer.addActionListener(e -> {
                glowAlpha += entrar ? 0.08f : -0.08f;
                if (glowAlpha >= 1f) { glowAlpha = 1f; glowTimer.stop(); }
                if (glowAlpha <= 0f) { glowAlpha = 0f; glowTimer.stop(); }
                repaint();
            });
            glowTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Glow exterior
            if (glowAlpha > 0) {
                g2.setColor(new Color(99, 102, 241, (int)(50 * glowAlpha)));
                g2.fillRoundRect(-4, -4, getWidth() + 8, getHeight() + 8, 20, 20);
            }

            // Fondo del botón
            Color base = hovered ? C_ACENTO_HOVER : C_ACENTO;
            GradientPaint grad = new GradientPaint(
                0, 0, base,
                0, getHeight(), base.darker()
            );
            g2.setPaint(grad);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

            // Reflejo superior
            g2.setColor(new Color(255, 255, 255, 20));
            g2.fillRoundRect(0, 0, getWidth(), getHeight() / 2, 14, 14);

            super.paintComponent(g);
            g2.dispose();
        }
    }

}