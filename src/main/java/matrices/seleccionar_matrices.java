package matrices;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Rediseño moderno de frm_seleccionar_matriz
 * Lógica original intacta — solo mejoras visuales
 */
public class seleccionar_matrices extends JFrame {

    // ── Paleta de colores centralizada ──────────────────────────────────────
    private static final Color C_FONDO        = new Color(13, 13, 25);
    private static final Color C_ACENTO       = new Color(99, 102, 241);
    private static final Color C_ACENTO_HOVER = new Color(124, 127, 255);
    private static final Color C_TEXTO        = new Color(236, 237, 255);
    private static final Color C_TEXTO_SUAVE  = new Color(148, 150, 200);
    private static final Color C_BORDE        = new Color(55, 55, 90);

    public seleccionar_matrices() {
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Calculadora de Matrices");
        setResizable(false); 
        setUndecorated(true); 
        setBackground(new Color(0, 0, 0, 0)); 
        
        // Panel raíz con fondo degradado
        PanelFondo root = new PanelFondo();
        root.setLayout(new GridBagLayout());
        root.setBorder(BorderFactory.createLineBorder(C_BORDE, 0));
        setContentPane(root);

        // Permite mover la ventana sin barra de título
        FrameMover mover = new FrameMover(this, root);

        // ── Tarjeta central ─────────────────────────────────────────────────
        PanelTarjeta tarjeta = new PanelTarjeta();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(
            Matrices.escalarInt(48),   // top
            Matrices.escalarInt(40),   // left
            Matrices.escalarInt(48),   // bottom
            Matrices.escalarInt(40)    // right
        ));
        tarjeta.setPreferredSize(Matrices.escalar(460, 440));
        

        // Botón cerrar (X) arriba a la derecha
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0));
        topBar.setOpaque(false);
        JButton btnCerrar = new BotonIcono("X");
        btnCerrar.addActionListener(e -> System.exit(0));
        topBar.add(btnCerrar);
        tarjeta.add(topBar);

        // Ícono decorativo
        ImageIcon imgOriginal = new ImageIcon(getClass().getResource("/matrices/1809396.png"));
        Image imgEscalada = imgOriginal.getImage().getScaledInstance(Matrices.escalarInt(64),
            Matrices.escalarInt(64),
            Image.SCALE_SMOOTH);
        JLabel icono = new JLabel(new ImageIcon(imgEscalada), SwingConstants.CENTER);
        icono.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.add(icono);
        tarjeta.add(Box.createVerticalStrut(16));
        
        // Título
        JLabel titulo = new JLabel("Calculadora de Matrices", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(20)));
        titulo.setForeground(C_TEXTO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.add(titulo);
        tarjeta.add(Box.createVerticalStrut(6));

        // Subtítulo
        JLabel subtitulo = new JLabel("Selecciona el tamaño de matriz", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN,Matrices.escalarInt(13)));
        subtitulo.setForeground(C_TEXTO_SUAVE);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.add(subtitulo);
        tarjeta.add(Box.createVerticalStrut(32));

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 14, 0));
        panelBotones.setOpaque(false);
        panelBotones.setMaximumSize(new Dimension(Matrices.escalarInt(280),Matrices.escalarInt(52)));
        panelBotones.setAlignmentX(Component.CENTER_ALIGNMENT);

        BotonMatriz btn2x2 = new BotonMatriz("2×2", "Matriz 2x2");
        BotonMatriz btn3x3 = new BotonMatriz("3×3", "Matriz 3x3");

        btn2x2.addActionListener(e -> {
            matriz2x2 abrir = new matriz2x2();
            abrir.setVisible(true);
            this.dispose();
        });

        btn3x3.addActionListener(e -> {
            matriz3x3 abrir = new matriz3x3();
            abrir.setVisible(true);
            this.dispose();
        });

        panelBotones.add(btn2x2);
        panelBotones.add(btn3x3);
        tarjeta.add(panelBotones);
        tarjeta.add(Box.createVerticalStrut(20));

        // Pie de tarjeta
        JLabel pie = new JLabel("Cramer · Fracciones exactas", SwingConstants.CENTER);
        pie.setFont(new Font("Segoe UI", Font.PLAIN,Matrices.escalarInt(11)));
        pie.setForeground(new Color(80, 82, 120));
        pie.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.add(pie);

        root.add(tarjeta);

        Dimension d = Matrices.escalar(460, 440);
        setSize(d.width, d.height);
        setLocationRelativeTo(null);

        // Animación fade-in al abrir
        setOpacity(0f);
        Timer fadeIn = new Timer(5, null);
        final float[] op = {0f};
        fadeIn.addActionListener(e -> {
            op[0] += 0.06f;
            if (op[0] >= 1f) { op[0] = 1f; fadeIn.stop(); }
            setOpacity(op[0]);
        });
        fadeIn.start();
    }


    // Componentes internos
 
    private static class PanelFondo extends JPanel {
        PanelFondo() { setOpaque(true); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(C_FONDO);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(),24,24);
            // Brillo sutil en el centro
            RadialGradientPaint glow = new RadialGradientPaint(
                getWidth() / 2f, getHeight() / 2f, getWidth() * 0.6f,
                new float[]{0f, 1f},
                new Color[]{new Color(50, 40, 100, 60), new Color(0, 0, 0, 0)}
            );
            g2.setPaint(glow);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 50,50);
            g2.dispose();
        }
    }

    /** Tarjeta con borde redondeado y sombra */
    private static class PanelTarjeta extends JPanel {
        PanelTarjeta() { setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Sombra
            for (int i = 8; i >= 1; i--) {
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fillRoundRect(i, i + 4, getWidth() - i * 2, getHeight() - i * 2, 24, 24);
            }
            // Fondo tarjeta
            g2.setColor(C_FONDO);
            g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 24, 24);
            // Borde sutil
            g2.setColor(C_FONDO);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, getWidth() - 9, getHeight() - 9, 24, 24);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Botón principal de selección de matriz */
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
            setFont(new Font("Segoe UI", Font.BOLD, Matrices.escalarInt(22)));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(Matrices.escalarInt(120), Matrices.escalarInt(52)));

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

    /** Botón pequeño para la X de cerrar */
    private static class BotonIcono extends JButton {
        private boolean hovered = false;
        BotonIcono(String texto) {
            super(texto);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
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
            } else {
                setForeground(new Color(100, 102, 150));
            }
            super.paintComponent(g);
        }
    }

    /** Permite arrastrar la ventana sin barra de título */
    private static class FrameMover extends MouseAdapter {
        private final JFrame frame;
        private Point inicio;
        FrameMover(JFrame frame, JComponent comp) {
            this.frame = frame;
            comp.addMouseListener(this);
            comp.addMouseMotionListener(this);
        }
        public void mousePressed(MouseEvent e)  { inicio = e.getPoint(); }
        public void mouseDragged(MouseEvent e) {
            Point pos = frame.getLocation();
            frame.setLocation(pos.x + e.getX() - inicio.x, pos.y + e.getY() - inicio.y);
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Main (no modificar para uso con Matrices.java)
    // ════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try { com.formdev.flatlaf.FlatDarkLaf.setup(); } catch (Exception ignored) {}
        EventQueue.invokeLater(() -> new seleccionar_matrices().setVisible(true));
    }
}