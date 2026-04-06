package matrices;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class matriz3x3 extends JFrame {

    //Paleta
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

    // Campos
    private CampoModerno txt_11, txt_12, txt_13, txt_21, txt_22, txt_23, txt_31, txt_32, txt_33;
    private CampoModerno txt_sol1, txt_sol2, txt_sol3;
    private CampoModerno txt_maxX1, txt_maxX2, txt_maxX3;

    private final StringBuilder historial = new StringBuilder();

    public matriz3x3() {
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Matrices 3×3");
        setResizable(false);
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 0));
        setContentPane(root);
        new FrameMover(this, root);

        // Barra superior 
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 0, 16));
        
        JPanel SUBtopBar = new JPanel(new BorderLayout());
        SUBtopBar.setOpaque(false);

        JLabel titulo = new JLabel("Matrices 3×3");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(16)));
        titulo.setForeground(C_TEXTO);

        JLabel subtitulo = new JLabel("  ·  Cramer");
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

        //BOTÓN REGRESAR
        BotonMatriz btnRegresar = new BotonMatriz("Regresar", "Menú de selección");
        btnRegresar.addActionListener(e -> {
            new seleccionar_matrices().setVisible(true);
            dispose();
        });
        SUBtopBar.add(btnRegresar, BorderLayout.WEST);

        // Contenido central 
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Dimension boxSize = new Dimension(Matrices.escalarInt(50), Matrices.escalarInt(50));

        //FILA 1
        txt_11 = new CampoModerno(""); txt_11.setPreferredSize(boxSize);
        gbc.gridy = 0; gbc.gridx = 0; centro.add(txt_11, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        txt_12 = new CampoModerno(""); txt_12.setPreferredSize(boxSize);
        gbc.gridx = 2; centro.add(txt_12, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        txt_13 = new CampoModerno(""); txt_13.setPreferredSize(boxSize);
        gbc.gridx = 4; centro.add(txt_13, gbc);
        gbc.gridx = 5; centro.add(labelX("X3"), gbc);
        gbc.gridx = 6; centro.add(labelX("="), gbc);
        txt_sol1 = new CampoModerno(""); txt_sol1.setPreferredSize(boxSize);
        gbc.gridx = 7; centro.add(txt_sol1, gbc);

        //FILA 2
        txt_21 = new CampoModerno(""); txt_21.setPreferredSize(boxSize);
        gbc.gridy = 1; gbc.gridx = 0; centro.add(txt_21, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        txt_22 = new CampoModerno(""); txt_22.setPreferredSize(boxSize);
        gbc.gridx = 2; centro.add(txt_22, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        txt_23 = new CampoModerno(""); txt_23.setPreferredSize(boxSize);
        gbc.gridx = 4; centro.add(txt_23, gbc);
        gbc.gridx = 5; centro.add(labelX("X3"), gbc);
        gbc.gridx = 6; centro.add(labelX("="), gbc);
        txt_sol2 = new CampoModerno(""); txt_sol2.setPreferredSize(boxSize);
        gbc.gridx = 7; centro.add(txt_sol2, gbc);

        // FILA 3
        txt_31 = new CampoModerno(""); txt_31.setPreferredSize(boxSize);
        gbc.gridy = 2; gbc.gridx = 0; centro.add(txt_31, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        txt_32 = new CampoModerno(""); txt_32.setPreferredSize(boxSize);
        gbc.gridx = 2; centro.add(txt_32, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        txt_33 = new CampoModerno(""); txt_33.setPreferredSize(boxSize);
        gbc.gridx = 4; centro.add(txt_33, gbc);
        gbc.gridx = 5; centro.add(labelX("X3"), gbc);
        gbc.gridx = 6; centro.add(labelX("="), gbc);
        txt_sol3 = new CampoModerno(""); txt_sol3.setPreferredSize(boxSize);
        gbc.gridx = 7; centro.add(txt_sol3, gbc);

        // MAXIMIZAR
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 3;
        gbc.insets = new Insets(20, 5, 5, 5);
        centro.add(etiquetaSeccion("Maximizar"), gbc);

        gbc.insets = new Insets(5, 5, 5, 5); gbc.gridwidth = 1; gbc.gridy = 4;
        txt_maxX1 = new CampoModerno(""); txt_maxX1.setPreferredSize(boxSize);
        gbc.gridx = 0; centro.add(txt_maxX1, gbc);
        gbc.gridx = 1; centro.add(labelX("X1"), gbc);
        txt_maxX2 = new CampoModerno(""); txt_maxX2.setPreferredSize(boxSize);
        gbc.gridx = 2; centro.add(txt_maxX2, gbc);
        gbc.gridx = 3; centro.add(labelX("X2"), gbc);
        txt_maxX3 = new CampoModerno(""); txt_maxX3.setPreferredSize(boxSize);
        gbc.gridx = 4; centro.add(txt_maxX3, gbc);
        gbc.gridx = 5; centro.add(labelX("X3"), gbc);

        //BOTONES INFERIORES
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 3; gbc.insets = new Insets(25, 5, 10, 5);
        BotonMatriz btnNuevo = new BotonMatriz("Nuevo", "Limpiar campos");
        btnNuevo.addActionListener(e -> limpiar());
        centro.add(btnNuevo, gbc);

        gbc.gridx = 5; gbc.gridwidth = 3;
        BotonMatriz btnResultado = new BotonMatriz("Resultado", "Calcular solución");
        btnResultado.addActionListener(e -> calcular());
        centro.add(btnResultado, gbc);

        root.add(centro, BorderLayout.CENTER);

        
        Dimension d = Matrices.escalar(460, 440);
        setSize(d.width, d.height);
        setLocationRelativeTo(null); // Centra
        

        // Animación Fade-in
        setOpacity(0f);
        Timer fadeIn = new Timer(5, e -> {
            float op = getOpacity() + 0.07f;
            if (op >= 1f) { setOpacity(1f); ((Timer)e.getSource()).stop(); }
            else setOpacity(op);
        });
        fadeIn.start();
    }

    private void calcular() {
        try {
            double a1 = Double.parseDouble(txt_11.getText()), a2 = Double.parseDouble(txt_12.getText()), a3 = Double.parseDouble(txt_13.getText());
            double b1 = Double.parseDouble(txt_21.getText()), b2 = Double.parseDouble(txt_22.getText()), b3 = Double.parseDouble(txt_23.getText());
            double c1 = Double.parseDouble(txt_31.getText()), c2 = Double.parseDouble(txt_32.getText()), c3 = Double.parseDouble(txt_33.getText());
            double s1 = Double.parseDouble(txt_sol1.getText()), s2 = Double.parseDouble(txt_sol2.getText()), s3 = Double.parseDouble(txt_sol3.getText());
            double mx1 = Double.parseDouble(txt_maxX1.getText()), mx2 = Double.parseDouble(txt_maxX2.getText()), mx3 = Double.parseDouble(txt_maxX3.getText());

            String res = fx.cramer3x3S(a1, a2, a3, b1, b2, b3, c1, c2, c3, mx1, mx2, mx3, s1, s2, s3);
            historial.append(res).append("\n\n─────────────────────\n\n");
            mostrarResultados(res);
        } catch (NumberFormatException e) {
            mostrarError("Ingresa valores numéricos válidos");
        }
    }

    private void limpiar() {
        CampoModerno[] campos = {txt_11, txt_12, txt_13, txt_21, txt_22, txt_23, txt_31, txt_32, txt_33, txt_sol1, txt_sol2, txt_sol3, txt_maxX1, txt_maxX2, txt_maxX3};
        for (CampoModerno c : campos) c.setText("");
    }

    private void mostrarResultados(String texto) {
        JDialog dialog = new JDialog(this, "Resultado", true);
        dialog.setUndecorated(true);
        dialog.setSize(Matrices.escalarInt(480), Matrices.escalarInt(400));
        dialog.setLocationRelativeTo(this);
        dialog.setBackground(new Color(0, 0, 0, 0));

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 0));
        dialog.setContentPane(root);
        new FrameMover(dialog, root);

        // Barra superior del dialog
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 16));

        JLabel tit = new JLabel("Resultado  ·  3x3");
        tit.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(15)));
        tit.setForeground(C_VERDE);

        JButton cerrar = new matriz2x2.BotonIcono("X");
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

        matriz2x2.BotonAccion btnHistorial = new matriz2x2.BotonAccion("Ver historial", new Color(40,40,70), new Color(55,55,95));
        matriz2x2.BotonAccion btnCerrarBtn = new matriz2x2.BotonAccion("Cerrar", C_ACENTO, C_ACENTO_HOVER);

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

        JButton cerrar = new matriz2x2.BotonIcono("X");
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

        matriz2x2.BotonAccion btnLimpiarHist = new matriz2x2.BotonAccion("Limpiar historial", new Color(80,30,30), new Color(100,40,40));
        matriz2x2.BotonAccion btnCerrarBtn   = new matriz2x2.BotonAccion("Cerrar", C_ACENTO, C_ACENTO_HOVER);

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
        dialog.setUndecorated(true);
        dialog.setBackground(new Color(0, 0, 0, 0));
        dialog.setSize(Matrices.escalarInt(380), Matrices.escalarInt(160));
        dialog.setLocationRelativeTo(this);

        PanelFondo root = new PanelFondo();
        root.setLayout(new BorderLayout());
        root.setBackground(new Color(0, 0, 0, 0));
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
        matriz2x2.BotonAccion ok = new matriz2x2.BotonAccion("Entendido", new Color(100,30,30), new Color(140,40,40));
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

    // COMPONENTES INTERNOS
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
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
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
        public void mousePressed(MouseEvent e)  { inicio = e.getPoint(); }
        public void mouseDragged(MouseEvent e) {
            Point pos = frame.getLocation();
            frame.setLocation(pos.x + e.getX() - inicio.x, pos.y + e.getY() - inicio.y);
        }
    }

    public static void main(String[] args) {
        try { com.formdev.flatlaf.FlatDarkLaf.setup(); } catch (Exception e) {}
        EventQueue.invokeLater(() -> new matriz3x3().setVisible(true));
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