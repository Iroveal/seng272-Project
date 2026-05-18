import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Main extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private StepIndicator stepIndicator;

    private JPanel step1, step2, step3, step4, step5;

    public Main() {
        setTitle("ISO 15939 Measurement Simulator");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        stepIndicator = new StepIndicator();
        add(stepIndicator, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        buildStep1();
        buildStep2();
        buildStep3();
        buildStep4();
        buildStep5();

        add(cardPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void buildStep1() {
        step1 = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtUser = new JTextField(20);
        JTextField txtSchool = new JTextField(20);
        JTextField txtSession = new JTextField(20);

        gbc.gridx = 0; gbc.gridy = 0; step1.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; step1.add(txtUser, gbc);
        gbc.gridx = 0; gbc.gridy = 1; step1.add(new JLabel("School:"), gbc);
        gbc.gridx = 1; step1.add(txtSchool, gbc);
        gbc.gridx = 0; gbc.gridy = 2; step1.add(new JLabel("Session Name:"), gbc);
        gbc.gridx = 1; step1.add(txtSession, gbc);

        JButton btnNext = new JButton("Next");
        btnNext.addActionListener(e -> {
            if (txtUser.getText().trim().isEmpty() || txtSchool.getText().trim().isEmpty() || txtSession.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(step1, "All fields must be filled in before proceeding to the next step.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            } else {
                SessionData.getInstance().setUsername(txtUser.getText());
                SessionData.getInstance().setSchool(txtSchool.getText());
                SessionData.getInstance().setSessionName(txtSession.getText());

                refreshStep2();
                stepIndicator.setCurrentStep(2);
                cardLayout.show(cardPanel, "Step2");
            }
        });
        gbc.gridx = 1; gbc.gridy = 3; step1.add(btnNext, gbc);
        cardPanel.add(step1, "Step1");
    }

    private JComboBox<String> scenCombo;
    private JRadioButton rProd, rProc, rEdu, rHealth;

    private void buildStep2() {
        step2 = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        rProd = new JRadioButton("Product Quality", true);
        rProc = new JRadioButton("Process Quality");
        ButtonGroup bg1 = new ButtonGroup(); bg1.add(rProd); bg1.add(rProc);

        rEdu = new JRadioButton("Education", true);
        rHealth = new JRadioButton("Health");
        ButtonGroup bg2 = new ButtonGroup(); bg2.add(rEdu); bg2.add(rHealth);

        scenCombo = new JComboBox<>();

        gbc.gridx = 0; gbc.gridy = 0; step2.add(new JLabel("Quality Type:"), gbc);
        gbc.gridx = 1; step2.add(rProd, gbc);
        gbc.gridx = 2; step2.add(rProc, gbc);

        gbc.gridx = 0; gbc.gridy = 1; step2.add(new JLabel("Measurement Mode:"), gbc);
        gbc.gridx = 1; step2.add(rEdu, gbc);
        gbc.gridx = 2; step2.add(rHealth, gbc);

        gbc.gridx = 0; gbc.gridy = 2; step2.add(new JLabel("Select Scenario:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; step2.add(scenCombo, gbc);

        rEdu.addActionListener(e -> syncModeScenarios("Education"));
        rHealth.addActionListener(e -> syncModeScenarios("Health"));

        JButton btnPrev = new JButton("Previous");
        btnPrev.addActionListener(e -> {
            stepIndicator.setCurrentStep(1);
            cardLayout.show(cardPanel, "Step1");
        });

        JButton btnNext = new JButton("Next");
        btnNext.addActionListener(e -> {
            SessionData sd = SessionData.getInstance();
            sd.setSelectedQualityType(rProd.isSelected() ? "Product Quality" : "Process Quality");
            sd.setSelectedMode(rEdu.isSelected() ? "Education" : "Health");

            String selectedScenName = (String) scenCombo.getSelectedItem();
            ArrayList<Scenario> options = sd.getScenariosByMode(sd.getSelectedMode());
            for (Scenario s : options) {
                if (s.getName().equals(selectedScenName)) {
                    sd.setActiveScenario(s);
                    break;
                }
            }

            refreshStep3();
            stepIndicator.setCurrentStep(3);
            cardLayout.show(cardPanel, "Step3");
        });

        gbc.gridwidth = 1; gbc.gridx = 1; gbc.gridy = 3; step2.add(btnPrev, gbc);
        gbc.gridx = 2; step2.add(btnNext, gbc);

        cardPanel.add(step2, "Step2");
    }

    private void refreshStep2() {
        syncModeScenarios(rEdu.isSelected() ? "Education" : "Health");
    }

    private void syncModeScenarios(String mode) {
        scenCombo.removeAllItems();
        ArrayList<Scenario> scens = SessionData.getInstance().getScenariosByMode(mode);
        for (Scenario s : scens) {
            scenCombo.addItem(s.getName());
        }
    }

    private DefaultTableModel model3;
    private void buildStep3() {
        step3 = new JPanel(new BorderLayout(10, 10));
        String[] cols = {"Dimension (Weight)", "Metric", "Coefficient", "Direction", "Range", "Unit"};
        model3 = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model3);
        step3.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnPrev = new JButton("Previous");
        btnPrev.addActionListener(e -> {
            stepIndicator.setCurrentStep(2);
            cardLayout.show(cardPanel, "Step2");
        });
        JButton btnNext = new JButton("Next");
        btnNext.addActionListener(e -> {
            refreshStep4();
            stepIndicator.setCurrentStep(4);
            cardLayout.show(cardPanel, "Step4");
        });
        btnPanel.add(btnPrev); btnPanel.add(btnNext);
        step3.add(btnPanel, BorderLayout.SOUTH);

        cardPanel.add(step3, "Step3");
    }

    private void refreshStep3() {
        model3.setRowCount(0);
        Scenario active = SessionData.getInstance().getActiveScenario();
        if (active == null) return;

        for (Dimension d : active.getDimensions()) {
            for (Metric m : d.getMetrics()) {
                model3.addRow(new Object[]{
                        d.getName() + " (" + d.getCoefficient() + ")",
                        m.getName(),
                        m.getCoefficient(),
                        m.getDirection(),
                        m.getMin() + "-" + m.getMax(),
                        m.getUnit()
                });
            }
        }
    }

    private DefaultTableModel model4;
    private void buildStep4() {
        step4 = new JPanel(new BorderLayout(10, 10));
        String[] cols = {"Metric", "Direction", "Range", "Raw Value", "Normalized Score (1-5)", "Weight / Unit"};
        model4 = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model4);
        step4.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnPrev = new JButton("Previous");
        btnPrev.addActionListener(e -> {
            stepIndicator.setCurrentStep(3);
            cardLayout.show(cardPanel, "Step3");
        });
        JButton btnNext = new JButton("Next");
        btnNext.addActionListener(e -> {
            refreshStep5();
            stepIndicator.setCurrentStep(5);
            cardLayout.show(cardPanel, "Step5");
        });
        btnPanel.add(btnPrev); btnPanel.add(btnNext);
        step4.add(btnPanel, BorderLayout.SOUTH);

        cardPanel.add(step4, "Step4");
    }

    private void refreshStep4() {
        model4.setRowCount(0);
        Scenario active = SessionData.getInstance().getActiveScenario();
        if (active == null) return;

        for (Dimension d : active.getDimensions()) {
            for (Metric m : d.getMetrics()) {
                model4.addRow(new Object[]{
                        m.getName(),
                        m.getDirection(),
                        m.getMin() + "-" + m.getMax(),
                        m.getRawValue(),
                        m.calculateScore(),
                        m.getCoefficient() + "/" + m.getUnit()
                });
            }
        }
    }

    private JPanel progressContainer;
    private JLabel lblGapAnalysis;
    private RadarChartPanel radarPanel;

    private void buildStep5() {
        step5 = new JPanel(new BorderLayout(10, 10));

        progressContainer = new JPanel();
        progressContainer.setLayout(new BoxLayout(progressContainer, BoxLayout.Y_AXIS));
        progressContainer.setBorder(BorderFactory.createTitledBorder("Dimension Aggregations"));

        radarPanel = new RadarChartPanel();

        JPanel middlePanel = new JPanel(new GridLayout(1, 2, 10, 10));
        middlePanel.add(progressContainer);
        middlePanel.add(radarPanel);

        step5.add(middlePanel, BorderLayout.CENTER);

        lblGapAnalysis = new JLabel("Gap Analysis Loading...");
        lblGapAnalysis.setBorder(BorderFactory.createTitledBorder("System Action Report Summary"));
        lblGapAnalysis.setFont(new Font("Arial", Font.PLAIN, 13));
        step5.add(lblGapAnalysis, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        JButton btnPrev = new JButton("Previous");
        btnPrev.addActionListener(e -> {
            stepIndicator.setCurrentStep(4);
            cardLayout.show(cardPanel, "Step4");
        });
        btnPanel.add(btnPrev);
        step5.add(btnPanel, BorderLayout.SOUTH);

        cardPanel.add(step5, "Step5");
    }

    private void refreshStep5() {
        progressContainer.removeAll();
        Scenario active = SessionData.getInstance().getActiveScenario();
        if (active == null) return;

        Dimension worstDimension = null;
        double minScore = Double.MAX_VALUE;

        for (Dimension d : active.getDimensions()) {
            double avg = d.getWeightedAverage();

            // Format to 2 decimals for display
            double roundedAvg = Math.round(avg * 100.0) / 100.0;

            if (avg < minScore) {
                minScore = avg;
                worstDimension = d;
            }

            JPanel item = new JPanel(new BorderLayout(5, 5));
            item.add(new JLabel(d.getName() + " (" + roundedAvg + "/5.0)"), BorderLayout.WEST);

            JProgressBar bar = new JProgressBar(0, 50);
            bar.setValue((int)(avg * 10));
            bar.setForeground(avg >= 3.5 ? new Color(34, 139, 34) : Color.RED);
            item.add(bar, BorderLayout.CENTER);

            progressContainer.add(item);
        }

        if (worstDimension != null) {
            double gap = 5.0 - minScore;
            double roundedMinScore = Math.round(minScore * 100.0) / 100.0;
            double roundedGap = Math.round(gap * 100.0) / 100.0;

            String label;
            if (minScore >= 4.5) label = "Excellent";
            else if (minScore >= 3.5) label = "Good";
            else if (minScore >= 2.5) label = "Needs Improvement";
            else label = "Poor";

            String reportText = "<html>" +
                    "<b>Target Critical Area:</b> " + worstDimension.getName() + "<br>" +
                    "<b>Calculated Score:</b> " + roundedMinScore + " / 5.0<br>" +
                    "<b>Computed Gap Margin:</b> " + roundedGap + "<br>" +
                    "<b>System Quality Rating:</b> " + label + "<br><br>" +
                    "<font color='red'><b>\"This dimension has the lowest score and requires the most improvement.\"</b></font>" +
                    "</html>";
            lblGapAnalysis.setText(reportText);
        }

        radarPanel.repaint();
        progressContainer.revalidate();
        progressContainer.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}