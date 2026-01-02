// SID: 2229706
package model;
import java.util.List;
public class Job {
    private String title;
    private List<String> requiredSkills;
    public Job(String title, List<String> requiredSkills) {
        this.title = title;
        this.requiredSkills = requiredSkills;
    }
    public List<String> getRequiredSkills() { return requiredSkills; }
    public String getTitle() { return title; }
}