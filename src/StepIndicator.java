import javax.swing.*;
import java.awt.*;

public class StepIndicator extends JPanel {
    private final String[] steps = {"Profile", "Define", "Plan", "Collect", "Analyse"};
    private JLabel[] labels = new JLabel[5];

    public StepIndicator() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.LIGHT_GRAY));

        for (int i = 0; i < steps.length; i++) {
            labels[i] = new JLabel(steps[i]);
            labels[i].setFont(new Font("Arial", Font.PLAIN, 14));
            add(labels[i]);
            if (i < steps.length - 1) {
                add(new JLabel("→"));
            }
        }
        setCurrentStep(1);
    }

    public void setCurrentStep(int stepNum) {
        for (int i = 0; i < steps.length; i++) {
            int currentLoopIndex = i + 1;
            if (currentLoopIndex < stepNum) {
                labels[i].setText("✓ " + steps[i]);
                labels[i].setFont(new Font("Arial", Font.PLAIN, 14));
                labels[i].setForeground(new Color(34, 139, 34));
            } else if (currentLoopIndex == stepNum) {
                labels[i].setText(steps[i]);
                labels[i].setFont(new Font("Arial", Font.BOLD, 16));
                labels[i].setForeground(Color.BLUE);
            } else {
                labels[i].setText(steps[i]);
                labels[i].setFont(new Font("Arial", Font.PLAIN, 14));
                labels[i].setForeground(Color.GRAY);
            }
        }
    }
}