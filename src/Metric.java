public class Metric {
    private String name;
    private double coefficient;
    private String direction;
    private double min;
    private double max;
    private String unit;
    private double rawValue;

    public Metric(String name, double coefficient, String direction, double min, double max, String unit, double rawValue) {
        this.name = name;
        this.coefficient = coefficient;
        this.direction = direction;
        this.min = min;
        this.max = max;
        this.unit = unit;
        this.rawValue = rawValue;
    }

    public String getName() { return name; }
    public double getCoefficient() { return coefficient; }
    public String getDirection() { return direction; }
    public double getMin() { return min; }
    public double getMax() { return max; }
    public String getUnit() { return unit; }
    public double getRawValue() { return rawValue; }

    public double calculateScore() {
        double score;
        if (direction.equalsIgnoreCase("Higher↑") || direction.contains("Higher")) {
            score = 1.0 + ((rawValue - min) / (max - min)) * 4.0;
        } else {
            score = 5.0 - ((rawValue - min) / (max - min)) * 4.0;
        }

        if (score < 1.0) score = 1.0;
        if (score > 5.0) score = 5.0;

        return Math.round(score * 2.0) / 2.0;
    }
}