import javax.swing.*;
import java.awt.*;

public class TreasureIcon implements Icon {
    @Override
    public int getIconWidth() { return 34; }

    @Override
    public int getIconHeight() { return 34; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Treasure Chest Body and Lid
        g2.setColor(new Color(139, 69, 19));
        g2.fillRoundRect(x + 4, y + 13, 26, 16, 4, 4);
        g2.setColor(new Color(160, 82, 45));
        g2.fillRoundRect(x + 4, y + 7, 26, 8, 6, 6);

        // Treasure Gold Trim and Lock
        g2.setColor(new Color(255, 215, 0));
        g2.fillRect(x + 8, y + 7, 3, 22);
        g2.fillRect(x + 23, y + 7, 3, 22);
        g2.drawRoundRect(x + 4, y + 7, 26, 22, 5, 5);

        g2.fillRect(x + 14, y + 12, 6, 6);
        g2.setColor(Color.BLACK);
        g2.fillOval(x + 16, y + 14, 2, 2);

        g2.dispose();
    }
}
