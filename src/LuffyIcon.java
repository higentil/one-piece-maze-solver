import javax.swing.*;
import java.awt.*;

public class LuffyIcon implements Icon {
    @Override
    public int getIconWidth() { return 36; }

    @Override
    public int getIconHeight() { return 36; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Straw Hat
        g2.setColor(new Color(244, 208, 63));
        g2.fillOval(x + 2, y + 9, 32, 10);
        g2.setColor(new Color(183, 149, 11));
        g2.drawOval(x + 2, y + 9, 32, 10);

        // Face
        g2.setColor(new Color(255, 219, 172));
        g2.fillOval(x + 8, y + 11, 20, 20);

        // Black Hair
        g2.setColor(Color.BLACK);
        g2.fillPolygon(new int[]{x + 6, x + 9, x + 11}, new int[]{y + 18, y + 13, y + 17}, 3);
        g2.fillPolygon(new int[]{x + 30, x + 27, x + 25}, new int[]{y + 18, y + 13, y + 17}, 3);

        // Straw Hat Dome and Red Ribbon
        g2.setColor(new Color(244, 208, 63));
        g2.fillArc(x + 8, y + 2, 20, 18, 0, 180);
        g2.setColor(new Color(183, 149, 11));
        g2.drawArc(x + 8, y + 2, 20, 18, 0, 180);

        g2.setColor(new Color(211, 47, 47));
        g2.fillRect(x + 8, y + 9, 20, 3);

        // Eyes
        g2.setColor(Color.BLACK);
        g2.fillOval(x + 12, y + 16, 3, 4);
        g2.fillOval(x + 21, y + 16, 3, 4);

        // Eye Scar
        g2.setColor(new Color(169, 50, 38));
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawLine(x + 20, y + 21, x + 25, y + 21);
        g2.drawLine(x + 21, y + 20, x + 21, y + 22);
        g2.drawLine(x + 24, y + 20, x + 24, y + 22);

        // Big Grin
        g2.setColor(Color.WHITE);
        g2.fillArc(x + 11, y + 19, 14, 10, 180, 180);
        g2.setColor(Color.BLACK);
        g2.drawArc(x + 11, y + 19, 14, 10, 180, 180);
        g2.drawLine(x + 11, y + 24, x + 25, y + 24);

        g2.dispose();
    }
}
