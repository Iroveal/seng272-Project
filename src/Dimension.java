import java.util.ArrayList;

public class Dimension {
    private String name;
    private double coefficient;
    private ArrayList<Metric> metrics;

    public Dimension(String name, double coefficient) {
        this.name = name;
        this.coefficient = coefficient;
        this.metrics = new ArrayList<>();
    }

    public String getName() { return name; }
    public double getCoefficient() { return coefficient; }
    public ArrayList<Metric> getMetrics() { return metrics; }

    public void addMetric(Metric m) {
        metrics.add(m);
    }

    public double getWeightedAverage() {
        double totalWeightedScore = 0;
        double totalMetricCoeff = 0;
        for (Metric m : metrics) {
            totalWeightedScore += (m.calculateScore() * m.getCoefficient());
            totalMetricCoeff += m.getCoefficient();
        }
        if (totalMetricCoeff == 0) return 1.0;
        return totalWeightedScore / totalMetricCoeff;
    }
}