package de.capri.GUIElements;

import java.awt.*;
import javax.swing.border.LineBorder;

/** Liseré des cadres : orange, blanc, vert (couleurs de la Côte d'Ivoire). */
public class AgpLineBorder extends LineBorder {
    private static final long serialVersionUID = 1L;
    static final Color ORANGE = new Color(247, 127, 0);
    static final Color VERT = new Color(0, 158, 96);

    AgpLineBorder() {
        super(ORANGE, 2);
        this.roundedCorners = true;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new LinearGradientPaint((float) x, (float) y, (float) (x + width), (float) (y + height),
                    new float[] {0f, 0.5f, 1f}, new Color[] {ORANGE, new Color(235, 235, 235), VERT}));
            g2.setStroke(new BasicStroke(thickness));
            float o = thickness / 2f;
            g2.draw(new java.awt.geom.RoundRectangle2D.Float(x + o, y + o, width - thickness, height - thickness, 8, 8));
        } finally {
            g2.dispose();
        }
    }
}
