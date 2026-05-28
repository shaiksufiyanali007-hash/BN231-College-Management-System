package model;

public class Unit {

    private String code;
    private String name;
    private int credits;
    private String description;
    private String prerequisites;

    // Backward-compatible constructor used by old code/tests
    public Unit(String code, String name) {
        this(code, name, 0, "", "None");
    }

    public Unit(String code, String name, int credits, String description, String prerequisites) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.description = description;
        this.prerequisites = prerequisites;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public String getDescription() {
        return description;
    }

    public String getPrerequisites() {
        return prerequisites;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrerequisites(String prerequisites) {
        this.prerequisites = prerequisites;
    }

    @Override
    public String toString() {
        return code + " - " + name;
    }
}
