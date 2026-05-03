package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UITheme {

    // ─── Color Palette — Modern Blue/White like Blueiot ──────────────────────
    public static final Color BG_PAGE      = new Color(240, 245, 255);   // light blue-grey page
    public static final Color BG_WHITE     = new Color(255, 255, 255);   // white card
    public static final Color BG_SIDEBAR   = new Color(23,  58, 130);    // deep navy blue sidebar
    public static final Color BG_HEADER    = new Color(255, 255, 255);   // white header
    public static final Color BG_INPUT     = new Color(248, 250, 255);   // very light blue input bg
    public static final Color BG_ROW_ALT  = new Color(245, 248, 255);   // alternating table row

    public static final Color ACCENT_BLUE   = new Color(37,  99, 235);   // primary brand blue
    public static final Color ACCENT_BLUE2  = new Color(96, 165, 250);   // lighter blue
    public static final Color ACCENT_GREEN  = new Color(16, 185, 129);   // success green
    public static final Color ACCENT_ORANGE = new Color(245, 158, 11);   // amber warning
    public static final Color ACCENT_RED    = new Color(239, 68,  68);   // danger red
    public static final Color ACCENT_INDIGO = new Color(99,  102, 241);  // indigo accent

    public static final Color TEXT_DARK    = new Color(15,  23,  42);    // near-black
    public static final Color TEXT_BODY    = new Color(51,  65,  85);    // body grey
    public static final Color TEXT_MUTED   = new Color(100, 116, 139);   // muted
    public static final Color TEXT_WHITE   = Color.WHITE;

    public static final Color BORDER_LIGHT = new Color(209, 221, 245);   // soft blue border
    public static final Color BORDER_FOCUS = new Color(37,  99, 235);    // focus ring

    // ─── Fonts ────────────────────────────────────────────────────────────────
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD,  24);
    public static final Font FONT_HEAD  = new Font("SansSerif", Font.BOLD,  16);
    public static final Font FONT_SUB   = new Font("SansSerif", Font.BOLD,  13);
    public static final Font FONT_BODY  = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_SMALL = new Font("SansSerif", Font.PLAIN, 11);
    public static final Font FONT_MONO  = new Font("Monospaced",Font.PLAIN, 12);

    // ─── Global Look ──────────────────────────────────────────────────────────
    public static void applyGlobalLook() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        UIManager.put("Panel.background",              BG_PAGE);
        UIManager.put("OptionPane.background",         BG_WHITE);
        UIManager.put("OptionPane.messageForeground",  TEXT_DARK);
        UIManager.put("TabbedPane.background",         BG_PAGE);
        UIManager.put("TabbedPane.foreground",         TEXT_BODY);
        UIManager.put("TabbedPane.selected",           BG_WHITE);
        UIManager.put("TabbedPane.selectedForeground", ACCENT_BLUE);
        UIManager.put("TabbedPane.light",              BORDER_LIGHT);
        UIManager.put("TabbedPane.shadow",             BORDER_LIGHT);
        UIManager.put("TabbedPane.darkShadow",         BORDER_LIGHT);
        UIManager.put("ScrollPane.background",         BG_PAGE);
    }

    // ─── Label ────────────────────────────────────────────────────────────────
    public static JLabel makeLabel(String text, Font font, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(color);
        return l;
    }

    // ─── Primary Button (filled blue/colored) ─────────────────────────────────
    public static JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // shadow
                g2.setColor(new Color(0, 0, 0, 20));
                g2.fillRoundRect(1, 3, getWidth()-2, getHeight()-2, 10, 10);
                // button face
                Color face = getModel().isPressed() ? bg.darker()
                           : getModel().isRollover() ? bg.darker()
                           : bg;
                g2.setColor(face);
                g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-3, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(fg);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 20, 8, 20));
        return btn;
    }

    // ─── Outline Button (white bg, blue border) ───────────────────────────────
    public static JButton makeOutlineButton(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bgc = getModel().isRollover() ? new Color(237,242,255) : BG_WHITE;
                g2.setColor(bgc);
                g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.setColor(ACCENT_BLUE);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-2, getHeight()-2, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(ACCENT_BLUE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(7, 16, 7, 16));
        return btn;
    }

    // ─── Text Field ───────────────────────────────────────────────────────────
    public static JTextField makeField(int cols) {
        JTextField f = new JTextField(cols);
        f.setBackground(BG_INPUT);
        f.setForeground(TEXT_DARK);
        f.setCaretColor(ACCENT_BLUE);
        f.setFont(FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        return f;
    }

    // ─── Password Field ───────────────────────────────────────────────────────
    public static JPasswordField makePassField(int cols) {
        JPasswordField f = new JPasswordField(cols);
        f.setBackground(BG_INPUT);
        f.setForeground(TEXT_DARK);
        f.setCaretColor(ACCENT_BLUE);
        f.setFont(FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        return f;
    }

    // ─── Combo Box ────────────────────────────────────────────────────────────
    public static JComboBox<String> makeCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(BG_INPUT);
        cb.setForeground(TEXT_DARK);
        cb.setFont(FONT_BODY);
        cb.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        return cb;
    }

    // ─── Table ────────────────────────────────────────────────────────────────
    public static void styleTable(JTable t) {
        t.setBackground(BG_WHITE);
        t.setForeground(TEXT_BODY);
        t.setFont(FONT_BODY);
        t.setRowHeight(36);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);
        t.setGridColor(BORDER_LIGHT);
        t.setSelectionBackground(new Color(219, 234, 254));
        t.setSelectionForeground(TEXT_DARK);
        t.setIntercellSpacing(new Dimension(0, 0));

        // Alternating rows
        t.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                if (isSelected) {
                    setBackground(new Color(219, 234, 254));
                    setForeground(TEXT_DARK);
                } else {
                    setBackground(row % 2 == 0 ? BG_WHITE : BG_ROW_ALT);
                    setForeground(TEXT_BODY);
                }
                return this;
            }
        });

        // Blue header
        t.getTableHeader().setBackground(ACCENT_BLUE);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        t.getTableHeader().setPreferredSize(new Dimension(0, 38));
        t.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Header cell renderer - centered white text
        javax.swing.table.DefaultTableCellRenderer headerRenderer =
            new javax.swing.table.DefaultTableCellRenderer();
        headerRenderer.setBackground(ACCENT_BLUE);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font("SansSerif", Font.BOLD, 12));
        headerRenderer.setBorder(new EmptyBorder(0, 12, 0, 12));
        for (int i = 0; i < t.getColumnModel().getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }
    }

    // ─── Scroll Pane ──────────────────────────────────────────────────────────
    public static JScrollPane makeScroll(Component c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        sp.setBackground(BG_WHITE);
        sp.getViewport().setBackground(BG_WHITE);
        return sp;
    }

    // ─── White Card ───────────────────────────────────────────────────────────
    public static JPanel makeCard(int arc) {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // shadow
                g2.setColor(new Color(37, 99, 235, 14));
                g2.fillRoundRect(2, 4, getWidth()-4, getHeight()-2, arc, arc);
                // white face
                g2.setColor(BG_WHITE);
                g2.fillRoundRect(0, 0, getWidth()-2, getHeight()-3, arc, arc);
                // border
                g2.setColor(BORDER_LIGHT);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-3, getHeight()-4, arc, arc);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        return card;
    }

    // ─── Stat Card (used in Inventory Report) ─────────────────────────────────
    public static JPanel statCard(String value, String label, Color accent) {
        JPanel card = makeCard(14);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(16, 14, 16, 16));

        JPanel accentStrip = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0,0, accent, 0, getHeight(), accent.darker());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.dispose();
            }
        };
        accentStrip.setOpaque(false);
        accentStrip.setPreferredSize(new Dimension(5, 0));

        JPanel iconCircle = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 20));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        iconCircle.setOpaque(false);
        iconCircle.setPreferredSize(new Dimension(44, 44));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        textPanel.setOpaque(false);
        textPanel.setBorder(new EmptyBorder(0, 12, 0, 0));
        textPanel.add(makeLabel(value, new Font("SansSerif", Font.BOLD, 26), TEXT_DARK));
        textPanel.add(makeLabel(label, FONT_SMALL, TEXT_MUTED));

        card.add(accentStrip, BorderLayout.WEST);
        card.add(textPanel,   BorderLayout.CENTER);
        return card;
    }

    // ─── Page Section Title ───────────────────────────────────────────────────
    public static JPanel sectionTitle(String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.setOpaque(false);
        JPanel bar = new JPanel();
        bar.setBackground(ACCENT_BLUE);
        bar.setPreferredSize(new Dimension(4, 22));
        p.add(bar);
        p.add(makeLabel(text, FONT_HEAD, TEXT_DARK));
        return p;
    }
}
