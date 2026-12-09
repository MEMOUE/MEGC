package de.capri.GUIElements;

import java.awt.*;
import javax.swing.UIManager;
import javax.swing.border.*;

/** Cadre titré ; titre en vert de Côte d'Ivoire. */
public class AgpGrayTitledBorder extends TitledBorder {
    private static final long serialVersionUID = 1L;
    static final Color TITRE = new Color(0, 122, 74);

    public AgpGrayTitledBorder(String title, Font font) {
        super(title);
        if (font != null) setTitleFont(font.deriveFont(Font.BOLD));
        setTitleColor(TITRE);
        this.border = new CompoundBorder(new EmptyBorder(3, 3, 3, 3), new AgpLineBorder());
    }

    public AgpGrayTitledBorder(String title) {
        super(title);
        setTitleFont(UIManager.getFont("TitledBorder.font").deriveFont(Font.BOLD));
        setTitleColor(TITRE);
        this.border = new CompoundBorder(new EmptyBorder(3, 3, 3, 3), new AgpLineBorder());
    }
}
