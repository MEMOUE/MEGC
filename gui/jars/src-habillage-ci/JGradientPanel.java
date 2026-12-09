package de.capri.ggig;

import java.awt.*;
import javax.swing.JPanel;

/** Fond des panneaux : dégradé doux orange, blanc, vert (couleurs de la Côte d'Ivoire). */
public class JGradientPanel extends JPanel {
    private static final Color ORANGE_PALE = new Color(253, 222, 190);
    private static final Color BLANC = Color.WHITE;
    private static final Color VERT_PALE = new Color(196, 232, 212);

    public JGradientPanel(BorderLayout layout) { super(layout); }
    public JGradientPanel() { super(); }

    @Override
    protected void paintComponent(Graphics g) {
        if (!isOpaque()) return;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = Math.max(1, getWidth()), h = Math.max(1, getHeight());
        g2.setPaint(new LinearGradientPaint(0f, 0f, (float) w, (float) h,
                new float[] {0f, 0.5f, 1f}, new Color[] {ORANGE_PALE, BLANC, VERT_PALE}));
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
