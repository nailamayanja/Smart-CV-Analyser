// SID: 2229706
package processor;
import model.Candidate;
import model.Job;
import model.Skill;
import java.util.List;

public class JobMatcher {
    private Job job;
    public JobMatcher(Job job) { this.job = job; }

    public void rankCandidates(List<Candidate> candidates) {
        for (Candidate c : candidates) {
            double total = 0;
            double max = 0;

            for (String required : job.getRequiredSkills()) {
                max += 5;
                boolean matched = false;

                for (Skill s : c.getSkills()) {
                    if (s.getName().equalsIgnoreCase(required)) {
                        int weight = s.getProficiencyWeight();
                        total += weight;
                        matched = true;
                        c.addSkillFeedback("[✓] " + required + ": matched (" + s.getProficiency() + ")");
                        break;
                    }
                }

                if (!matched) {
                    c.addSkillFeedback("[X] " + required + ": not found");
                }
            }

            double score = (max > 0) ? (total / max) * 100 : 0;
            c.setScore(score);
        }
    }
}