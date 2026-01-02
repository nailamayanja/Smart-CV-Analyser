// SID: 2229706
package model;
import java.util.ArrayList;
import java.util.List;

public class Candidate {
    private String email;
    private List<Skill> skills;
    private double score;
    private List<String> skillFeedback = new ArrayList<>();

    public Candidate(String email, List<Skill> skills) {
        this.email = email;
        this.skills = skills;
        this.score = 0.0;
    }

    public String getEmail() { return email; }
    public List<Skill> getSkills() { return skills; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
    public void addSkillFeedback(String feedback) { skillFeedback.add(feedback); }
    public List<String> getSkillFeedback() { return skillFeedback; }
}