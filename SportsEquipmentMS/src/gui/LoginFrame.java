package gui;

import data.DataStore;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField     idField;
    private JPasswordField passField;
    private JLabel         errorLabel;

    public LoginFrame() {
        UITheme.applyGlobalLook();
        setTitle("Sports Equipment Management System");
        setSize(860, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_PAGE);
        setLayout(new BorderLayout());

        add(buildLeftPanel(),  BorderLayout.WEST);
        add(buildRightPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    // ─── Left Panel: Navy Blue Branding ──────────────────────────────────────

    private JPanel buildLeftPanel() {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // gradient background — navy to blue
                GradientPaint gp = new GradientPaint(
                    0, 0,           new Color(15, 40, 100),
                    0, getHeight(), new Color(37, 99, 235)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // decorative circles
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(-60, -60, 260, 260);
                g2.fillOval(getWidth()-80, getHeight()-100, 200, 200);
                g2.setColor(new Color(255, 255, 255, 7));
                g2.fillOval(20, getHeight()-160, 140, 140);

                // grid dots
                g2.setColor(new Color(255, 255, 255, 18));
                for (int x = 20; x < getWidth(); x += 28) {
                    for (int y = 20; y < getHeight(); y += 28) {
                        g2.fillOval(x, y, 2, 2);
                    }
                }
                g2.dispose();
            }
        };
        p.setPreferredSize(new Dimension(320, 0));
        p.setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(0, 30, 0, 30));

        // Trophy icon in circle
        JPanel iconCircle = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 35));
                g2.fillOval(0, 0, 76, 76);
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawOval(0, 0, 75, 75);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        iconCircle.setOpaque(false);
        iconCircle.setPreferredSize(new Dimension(76, 76));
        iconCircle.setMaximumSize(new Dimension(76, 76));
        iconCircle.setLayout(new GridBagLayout());
        JLabel iconLbl = new JLabel("🏆");
        iconLbl.setFont(new Font("SansSerif", Font.PLAIN, 34));
        iconCircle.add(iconLbl);

        // Title
        JLabel title1 = UITheme.makeLabel("Sports Equipment", new Font("SansSerif", Font.BOLD, 20), Color.WHITE);
        JLabel title2 = UITheme.makeLabel("Management System", new Font("SansSerif", Font.BOLD, 20), Color.WHITE);
        JLabel sub    = UITheme.makeLabel("FAST NUCES ·", UITheme.FONT_SMALL, new Color(180, 200, 255));

        // Feature bullets
        String[][] features = {
            {"📦", "Track equipment inventory"},
            {"📋", "Manage borrow requests"},
            {"📊", "Generate inventory reports"},
            {"💬", "Student feedback system"}
        };

        iconCircle.setAlignmentX(LEFT_ALIGNMENT);
        title1.setAlignmentX(LEFT_ALIGNMENT);
        title2.setAlignmentX(LEFT_ALIGNMENT);
        sub.setAlignmentX(LEFT_ALIGNMENT);

        content.add(iconCircle);
        content.add(Box.createVerticalStrut(20));
        content.add(title1);
        content.add(title2);
        content.add(Box.createVerticalStrut(8));
        content.add(sub);
        content.add(Box.createVerticalStrut(32));

        for (String[] feat : features) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
            row.setOpaque(false);
            row.setAlignmentX(LEFT_ALIGNMENT);
            JLabel dot = new JLabel(feat[0]);
            dot.setFont(new Font("SansSerif", Font.PLAIN, 13));
            JLabel txt = UITheme.makeLabel(feat[1], UITheme.FONT_SMALL, new Color(200, 220, 255));
            row.add(dot);
            row.add(txt);
            content.add(row);
        }

        p.add(content);
        return p;
    }

    // ─── Right Panel: Login Form ──────────────────────────────────────────────

    private JPanel buildRightPanel() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(UITheme.BG_PAGE);

        JPanel card = UITheme.makeCard(18);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(40, 44, 40, 44));
        card.setPreferredSize(new Dimension(400, 420));

        // Header
        JLabel welcome = UITheme.makeLabel("Welcome Back 👋", UITheme.FONT_TITLE, UITheme.TEXT_DARK);
        JLabel sub     = UITheme.makeLabel("Sign in to your account to continue", UITheme.FONT_BODY, UITheme.TEXT_MUTED);
        welcome.setAlignmentX(LEFT_ALIGNMENT);
        sub.setAlignmentX(LEFT_ALIGNMENT);

        card.add(welcome);
        card.add(Box.createVerticalStrut(4));
        card.add(sub);
        card.add(Box.createVerticalStrut(30));

        // Divider
        JSeparator sep = new JSeparator();
        sep.setForeground(UITheme.BORDER_LIGHT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sep);
        card.add(Box.createVerticalStrut(24));

        // ID field
        JLabel idLbl = UITheme.makeLabel("University ID", UITheme.FONT_SUB, UITheme.TEXT_BODY);
        idLbl.setAlignmentX(LEFT_ALIGNMENT);
        idField = UITheme.makeField(22);
        idField.setAlignmentX(LEFT_ALIGNMENT);
        idField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        idField.putClientProperty("JTextField.placeholderText", "e.g. 22P-4953");

        card.add(idLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(idField);
        card.add(Box.createVerticalStrut(16));

        // Password field
        JLabel passLbl = UITheme.makeLabel("Password", UITheme.FONT_SUB, UITheme.TEXT_BODY);
        passLbl.setAlignmentX(LEFT_ALIGNMENT);
        passField = UITheme.makePassField(22);
        passField.setAlignmentX(LEFT_ALIGNMENT);
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        card.add(passLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(passField);
        card.add(Box.createVerticalStrut(8));

        // Error
        errorLabel = UITheme.makeLabel("", UITheme.FONT_SMALL, UITheme.ACCENT_RED);
        errorLabel.setAlignmentX(LEFT_ALIGNMENT);
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(20));

        // Login button
        JButton loginBtn = UITheme.makeButton("  Sign In  →", UITheme.ACCENT_BLUE, Color.WHITE);
        loginBtn.setAlignmentX(LEFT_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        loginBtn.addActionListener(e -> doLogin());
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(20));

        // Demo hint card
        JPanel hint = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(239, 246, 255));
                g2.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.setColor(new Color(147, 197, 253));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        hint.setOpaque(false);
        hint.setLayout(new BoxLayout(hint, BoxLayout.Y_AXIS));
        hint.setBorder(new EmptyBorder(10, 14, 10, 14));
        hint.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        hint.setAlignmentX(LEFT_ALIGNMENT);

        JLabel hintTitle = UITheme.makeLabel("🔑  Demo Credentials", UITheme.FONT_SUB, UITheme.ACCENT_BLUE);
        JLabel hintLine1 = UITheme.makeLabel("Student:  22P-4953  /  pass123", UITheme.FONT_SMALL, UITheme.TEXT_BODY);
        JLabel hintLine2 = UITheme.makeLabel("Head:     SH001     /  head123", UITheme.FONT_SMALL, UITheme.TEXT_BODY);
        hintTitle.setAlignmentX(LEFT_ALIGNMENT);
        hintLine1.setAlignmentX(LEFT_ALIGNMENT);
        hintLine2.setAlignmentX(LEFT_ALIGNMENT);
        hint.add(hintTitle);
        hint.add(Box.createVerticalStrut(4));
        hint.add(hintLine1);
        hint.add(hintLine2);
        card.add(hint);

        // Enter key
        passField.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        });
        idField.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) passField.requestFocus();
            }
        });

        outer.add(card);
        return outer;
    }

    // ─── Login Logic ──────────────────────────────────────────────────────────

    private void doLogin() {
        String id   = idField.getText().trim();
        String pass = new String(passField.getPassword()).trim();

        if (id.isEmpty() || pass.isEmpty()) {
            errorLabel.setText("⚠  Please fill in all fields.");
            return;
        }
        User user = DataStore.getInstance().findUserByID(id);
        if (user == null) {
            errorLabel.setText("⚠  University ID not found.");
            return;
        }
        if (!user.isActive()) {
            errorLabel.setText("⚠  Account deactivated. Contact Sports Head.");
            return;
        }
        if (!user.getPassword().equals(pass)) {
            errorLabel.setText("⚠  Incorrect password.");
            return;
        }

        dispose();
        if (user.getRole().equals("SPORTS_HEAD")) {
            new SportsHeadDashboard((SportsHead) user);
        } else {
            new StudentDashboard((Student) user);
        }
    }
}
