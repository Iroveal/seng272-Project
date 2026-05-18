import java.util.ArrayList;
import java.util.HashMap;

public class SessionData {
    private static SessionData instance;

    private String username = "";
    private String school = "";
    private String sessionName = "";

    private String selectedQualityType = "Product Quality";
    private String selectedMode = "Education";
    private Scenario activeScenario = null;

    private HashMap<String, ArrayList<Scenario>> modeRegistry;

    private SessionData() {
        modeRegistry = new HashMap<>();
        initHardcodedData();
    }

    public static SessionData getInstance() {
        if (instance == null) {
            instance = new SessionData();
        }
        return instance;
    }

    private void initHardcodedData() {
        // Mode 1: Education Scenarios
        ArrayList<Scenario> eduScenarios = new ArrayList<>();

        // Scenario C
        Scenario scenc = new Scenario("Scenario C - Team Alpha");

        Dimension usability = new Dimension("Usability", 25);
        usability.addMetric(new Metric("SUS score", 50, "Higher↑", 0, 100, "points", 89));
        usability.addMetric(new Metric("Onboarding time", 50, "Lower↓", 0, 60, "min", 5));

        Dimension perf = new Dimension("Perf. Efficiency", 20);
        perf.addMetric(new Metric("Video start time", 50, "Lower↓", 0, 15, "sec", 3));
        perf.addMetric(new Metric("Concurrent exams", 50, "Higher↑", 0, 600, "users", 450));

        Dimension access = new Dimension("Accessibility", 20);
        access.addMetric(new Metric("WCAG compliance", 50, "Higher↑", 0, 100, "%", 95));
        access.addMetric(new Metric("Screen reader score", 50, "Higher↑", 0, 100, "%", 80));

        Dimension reliability = new Dimension("Reliability", 20);
        reliability.addMetric(new Metric("Uptime", 50, "Higher↑", 95, 100, "%", 99.5));
        reliability.addMetric(new Metric("MTTR", 50, "Lower↓", 0, 120, "min", 30));

        Dimension func = new Dimension("Func. Suitability", 15);
        func.addMetric(new Metric("Feature completion", 50, "Higher↑", 0, 100, "%", 90));
        func.addMetric(new Metric("Assignment submit rate", 50, "Higher↑", 0, 100, "%", 85));

        scenc.addDimension(usability);
        scenc.addDimension(perf);
        scenc.addDimension(access);
        scenc.addDimension(reliability);
        scenc.addDimension(func);
        eduScenarios.add(scenc);

        // Scenario D
        Scenario scend = new Scenario("Scenario D - Team Beta");
        Dimension simpleDim = new Dimension("General Quality", 100);
        simpleDim.addMetric(new Metric("Bug Count", 60, "Lower↓", 0, 50, "bugs", 12));
        simpleDim.addMetric(new Metric("User Satisfaction", 40, "Higher↑", 1, 5, "stars", 4.2));
        scend.addDimension(simpleDim);
        eduScenarios.add(scend);

        modeRegistry.put("Education", eduScenarios);

        // Mode 2: Health Scenarios
        ArrayList<Scenario> healthScenarios = new ArrayList<>();
        Scenario scenA = new Scenario("Scenario A - Clinic Sync");
        Dimension hDim1 = new Dimension("Patient Safety", 60);
        hDim1.addMetric(new Metric("Medication Errors", 100, "Lower↓", 0, 10, "incidents", 1));
        scenA.addDimension(hDim1);
        healthScenarios.add(scenA);

        Scenario scenB = new Scenario("Scenario B - Med Vitals");
        Dimension hDim2 = new Dimension("System Efficiency", 40);
        hDim2.addMetric(new Metric("Data Sync Delay", 100, "Lower↓", 0, 5, "sec", 0.8));
        scenB.addDimension(hDim2);
        healthScenarios.add(scenB);

        modeRegistry.put("Health", healthScenarios);
    }

    public String getUsername() { return username; }
    public void setUsername(String u) { this.username = u; }
    public String getSchool() { return school; }
    public void setSchool(String s) { this.school = s; }
    public String getSessionName() { return sessionName; }
    public void setSessionName(String sn) { this.sessionName = sn; }
    public String getSelectedQualityType() { return selectedQualityType; }
    public void setSelectedQualityType(String q) { this.selectedQualityType = q; }
    public String getSelectedMode() { return selectedMode; }
    public void setSelectedMode(String m) { this.selectedMode = m; }
    public Scenario getActiveScenario() { return activeScenario; }
    public void setActiveScenario(Scenario s) { this.activeScenario = s; }
    public ArrayList<Scenario> getScenariosByMode(String mode) { return modeRegistry.getOrDefault(mode, new ArrayList<>()); }
}