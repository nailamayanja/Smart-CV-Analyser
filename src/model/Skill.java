// SID: 2229706
package model;
public class Skill {
    private String name;
    private String proficiency;
    public Skill(String name, String proficiency) {
        this.name = name;
        this.proficiency = proficiency;
    }
    public String getName() { return name; }
    public String getProficiency() { return proficiency; }
    public int getProficiencyWeight() {
        switch (proficiency.toLowerCase()) {
            case "beginner": return 1;
            case "intermediate": return 3;
            case "expert": return 5;
            default: return 0;
        }
    }
}