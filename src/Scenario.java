import java.util.ArrayList;

public class Scenario {
    private String name;
    private ArrayList<Dimension> dimensions;

    public Scenario(String name) {
        this.name = name;
        this.dimensions = new ArrayList<>();
    }

    public String getName() { return name; }
    public ArrayList<Dimension> getDimensions() { return dimensions; }

    public void addDimension(Dimension d) {
        dimensions.add(d);
    }
}