import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RadarChartPanel extends JPanel {
    public RadarChartPanel() {
        setPreferredSize(new java.awt.Dimension(300, 250));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Scenario active = SessionData.getInstance().getActiveScenario();
        if (active == null) return;

        ArrayList<Dimension> dimensions = active.getDimensions();
        int numPoints = dimensions.size();
        if (numPoints < 1) return;

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        int maxRadius = Math.min(getWidth(), getHeight()) / 2 - 30;

        // Draw web rings
        g2.setColor(Color.LIGHT_GRAY);
        for (int r = 1; r <= 5; r++) {
            int currentRadius = (maxRadius * r) / 5;
            int[] xRing = new int[numPoints];
            int[] yRing = new int[numPoints];
            for (int i = 0; i < numPoints; i++) {
                double angle = i * 2 * Math.PI / numPoints - Math.PI / 2;
                xRing[i] = cx + (int) (Math.cos(angle) * currentRadius);
                yRing[i] = cy + (int) (Math.sin(angle) * currentRadius);
            }
            g2.drawPolygon(xRing, yRing, numPoints);
        }

        // Draw axes and plot points
        int[] xScore = new int[numPoints];
        int[] yScore = new int[numPoints];

        for (int i = 0; i < numPoints; i++) {
            Dimension d = dimensions.get(i);
            double score = d.getWeightedAverage();
            double angle = i * 2 * Math.PI / numPoints - Math.PI / 2;

            int ax = cx + (int) (Math.cos(angle) * maxRadius);
            int ay = cy + (int) (Math.sin(angle) * maxRadius);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(cx, cy, ax, ay);

            int sx = cx + (int) (Math.cos(angle) * ((score / 5.0) * maxRadius));
            int sy = cy + (int) (Math.sin(angle) * ((score / 5.0) * maxRadius));
            xScore[i] = sx;
            yScore[i] = sy;

            g2.setColor(Color.BLACK);
            g2.drawString(d.getName().substring(0, Math.min(d.getName().length(), 7)), ax - 15, ay > cy ? ay + 12 : ay - 5);
        }

        // Draw score shapes
        g2.setColor(new Color(0, 0, 255, 60));
        g2.fillPolygon(xScore, yScore, numPoints);
        g2.setColor(Color.BLUE);
        g2.setStroke(new BasicStroke(2f));
        g2.drawPolygon(xScore, yScore, numPoints);
    }
}