package compiladores;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.tree.ParseTree;

public class ParseTreeViewerRJR {

    private static final Color PRIMARY   = new Color(0x00, 0x55, 0xA6);
    private static final Color LIGHT_BG  = new Color(0xEA, 0xF2, 0xFF);
    private static final Color DARK_TEXT = new Color(0x0B, 0x2E, 0x4F);
    private static final Color ROW_ALT   = new Color(0xF3, 0xF8, 0xFF);
    private static final Color WHITE     = Color.WHITE;

    private static final String[] COLS = { "#", "Profundidad", "Tipo", "Nodo / Token", "Texto" };

    public static void mostrar(ParseTree tree, Parser parser) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Árbol de Parseo — Proyecto1RJR");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(1400, 920);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());
            frame.getContentPane().setBackground(WHITE);

            JPanel headerContainer = buildHeader(frame);

            // ── ÁRBOL centrado ────────────────────────────────────────────
            TreeViewer treeViewer = new TreeViewer(
                    Arrays.asList(parser.getRuleNames()), tree);
            treeViewer.setScale(1.4);
            treeViewer.setBackground(WHITE);
            treeViewer.setFont(new Font("Segoe UI", Font.BOLD, 13));

            JPanel centerWrapper = new JPanel(new GridBagLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setColor(new Color(0xF5, 0xF9, 0xFF));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                    g2.setColor(new Color(0xCC, 0xDD, 0xF0, 90));
                    int gap = 22;
                    for (int x = 0; x < getWidth(); x += gap)
                        for (int y = 0; y < getHeight(); y += gap)
                            g2.fillOval(x, y, 2, 2);
                    g2.dispose();
                }
            };
            centerWrapper.setOpaque(true);
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.anchor = GridBagConstraints.CENTER;
            centerWrapper.add(treeViewer, gbc);

            JScrollPane treeScroll = new JScrollPane(centerWrapper);
            treeScroll.getViewport().setBackground(new Color(0xF5, 0xF9, 0xFF));
            treeScroll.setBorder(BorderFactory.createEmptyBorder());
            treeScroll.getVerticalScrollBar().setUnitIncrement(20);
            treeScroll.getHorizontalScrollBar().setUnitIncrement(20);

            JPanel visitPanel = buildVisitPanel(tree, parser.getRuleNames());

            JSplitPane split = new JSplitPane(
                    JSplitPane.HORIZONTAL_SPLIT, treeScroll, visitPanel);
            split.setDividerLocation(860);
            split.setDividerSize(5);
            split.setResizeWeight(0.65);
            split.setBorder(BorderFactory.createEmptyBorder());
            split.setBackground(WHITE);

            JPanel statusBar = buildStatusBar();

            frame.add(headerContainer, BorderLayout.NORTH);
            frame.add(split,           BorderLayout.CENTER);
            frame.add(statusBar,       BorderLayout.SOUTH);
            frame.setVisible(true);
        });
    }

    // ─────────────────────────────────────────────────────────────────────
    // ENCABEZADO — imagen como JPanel para garantizar pintado correcto
    // ─────────────────────────────────────────────────────────────────────
    private static JPanel buildHeader(JFrame frame) {

        URL resource = ParseTreeViewerRJR.class.getResource("/images/EncabezadoAppProyecto.jpeg");
        Image headerImage = resource != null ? new ImageIcon(resource).getImage() : null;
        int origW = headerImage != null ? new ImageIcon(resource).getIconWidth()  : 1;
        int origH = headerImage != null ? new ImageIcon(resource).getIconHeight() : 1;

        // Panel que pinta la imagen — altura fija proporcional
        int imgH = Math.min((int)((double) origH / origW * 1400), 190);

        JPanel imgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (headerImage != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                            RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g2.drawImage(headerImage, 0, 0, getWidth(), getHeight(), this);
                    g2.dispose();
                }
            }
            @Override public Dimension getPreferredSize() { return new Dimension(1400, imgH); }
            @Override public Dimension getMinimumSize()   { return new Dimension(100,  imgH); }
            @Override public Dimension getMaximumSize()   { return new Dimension(Integer.MAX_VALUE, imgH); }
        };
        imgPanel.setOpaque(true);
        imgPanel.setAlignmentX(0f);

        // Redimensionar al cambiar tamaño de ventana
        frame.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                imgPanel.revalidate();
                imgPanel.repaint();
            }
        });

        // Títulos
        JLabel title = new JLabel("Visualización del Árbol de Parseo");
        title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Montserrat", Font.BOLD, 26));
        title.setForeground(PRIMARY);

        JLabel subtitle = new JLabel("Estructura gráfica generada por ANTLR · Regla inicial del programa");
        subtitle.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(DARK_TEXT);

        JLabel badge = new JLabel("  ANTLR Parse Tree Viewer  ");
        badge.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        badge.setHorizontalAlignment(SwingConstants.CENTER);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(PRIMARY);
        badge.setOpaque(true);
        badge.setBackground(LIGHT_BG);
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 85, 166, 80), 1, true),
                BorderFactory.createEmptyBorder(3, 10, 3, 10)));

        // Panel de textos centrados
        JPanel textPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(
                        0, getHeight() - 6, new Color(0, 85, 166, 60),
                        0, getHeight(),     new Color(0, 85, 166, 0));
                g2.setPaint(gp);
                g2.fillRect(0, getHeight() - 6, getWidth(), 6);
                g2.dispose();
            }
        };
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(WHITE);
        textPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 14, 0));
        textPanel.add(title);
        textPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        textPanel.add(subtitle);
        textPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        textPanel.add(badge);

        // Contenedor principal del header: imagen arriba, textos abajo
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(WHITE);
        container.add(imgPanel,   BorderLayout.NORTH);
        container.add(textPanel,  BorderLayout.CENTER);
        return container;
    }

    // ─────────────────────────────────────────────────────────────────────
    // PANEL DE VISITA DE NODOS
    // ─────────────────────────────────────────────────────────────────────
    private static JPanel buildVisitPanel(ParseTree tree, String[] ruleNames) {

        JLabel title = new JLabel("  Visita de Nodos");
        title.setFont(new Font("Montserrat", Font.BOLD, 15));
        title.setForeground(WHITE);
        title.setOpaque(true);
        title.setBackground(PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        title.setHorizontalAlignment(SwingConstants.LEFT);

        DefaultTableModel model = new DefaultTableModel(COLS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        collectNodes(tree, ruleNames, model, 0, new int[]{ 1 });

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(24);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(WHITE);
        table.setForeground(DARK_TEXT);
        table.setSelectionBackground(LIGHT_BG);
        table.setSelectionForeground(PRIMARY);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                if (sel) {
                    setBackground(LIGHT_BG);
                    setForeground(PRIMARY);
                } else {
                    setBackground(row % 2 == 0 ? WHITE : ROW_ALT);
                    setForeground(DARK_TEXT);
                }
                if (col == 2 && val != null) {
                    String v = val.toString();
                    if ("REGLA".equals(v))  setForeground(PRIMARY);
                    if ("TOKEN".equals(v))  setForeground(new Color(0x00, 0x8C, 0x45));
                    if ("HOJA".equals(v))   setForeground(new Color(0xB8, 0x5C, 0x00));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Montserrat", Font.BOLD, 12));
        header.setBackground(LIGHT_BG);
        header.setForeground(PRIMARY);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY));
        header.setPreferredSize(new Dimension(0, 30));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.LEFT);

        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(60);
        table.getColumnModel().getColumn(3).setPreferredWidth(160);
        table.getColumnModel().getColumn(4).setPreferredWidth(140);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(12);

        JLabel counter = new JLabel("  " + model.getRowCount() + " nodos visitados");
        counter.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        counter.setForeground(new Color(0, 85, 166, 160));
        counter.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0,
                new Color(0, 85, 166, 40)));
        panel.add(title,   BorderLayout.NORTH);
        panel.add(scroll,  BorderLayout.CENTER);
        panel.add(counter, BorderLayout.SOUTH);
        return panel;
    }

    // ─────────────────────────────────────────────────────────────────────
    // Recorrido DFS
    // ─────────────────────────────────────────────────────────────────────
    private static void collectNodes(
            ParseTree node, String[] ruleNames,
            DefaultTableModel model, int depth, int[] counter) {

        if (node == null) return;

        String tipo, nombre, texto;

        if (node instanceof org.antlr.v4.runtime.tree.TerminalNode tn) {
            org.antlr.v4.runtime.Token tok = tn.getSymbol();
            tipo   = tok.getType() == -1 ? "HOJA" : "TOKEN";
            nombre = tok.getType() == -1
                    ? "<EOF>"
                    : (tok.getType() < ruleNames.length
                            ? ruleNames[tok.getType()]
                            : "TOKEN_" + tok.getType());
            texto  = tok.getText();
        } else {
            int ruleIndex = ((org.antlr.v4.runtime.ParserRuleContext) node).getRuleIndex();
            tipo   = "REGLA";
            nombre = ruleIndex < ruleNames.length
                    ? ruleNames[ruleIndex]
                    : "regla_" + ruleIndex;
            texto  = node.getText().length() > 40
                    ? node.getText().substring(0, 40) + "…"
                    : node.getText();
        }

        String indent = "  ".repeat(depth);
        model.addRow(new Object[]{
                counter[0]++,
                depth,
                tipo,
                indent + nombre,
                texto
        });

        for (int i = 0; i < node.getChildCount(); i++)
            collectNodes(node.getChild(i), ruleNames, model, depth + 1, counter);
    }

    // ─────────────────────────────────────────────────────────────────────
    // BARRA DE ESTADO
    // ─────────────────────────────────────────────────────────────────────
    private static JPanel buildStatusBar() {
        JPanel bar = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(LIGHT_BG);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(0, 85, 166, 60));
                g2.drawLine(0, 0, getWidth(), 0);
                g2.dispose();
            }
        };
        bar.setLayout(new BoxLayout(bar, BoxLayout.X_AXIS));
        bar.setBorder(BorderFactory.createEmptyBorder(5, 16, 5, 16));
        bar.setPreferredSize(new Dimension(0, 28));

        JLabel left = new JLabel("Proyecto1RJR  ·  ANTLR 4  ·  Compiladores");
        left.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        left.setForeground(DARK_TEXT);

        JLabel right = new JLabel("© Rodrigo Javier Raul");
        right.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        right.setForeground(new Color(0, 85, 166, 160));

        bar.add(left);
        bar.add(Box.createHorizontalGlue());
        bar.add(right);
        return bar;
    }
}