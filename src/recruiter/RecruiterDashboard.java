// SID: 2229706
package recruiter;
import model.Candidate;
import java.util.List;

public class RecruiterDashboard {
    public static void display(List<Candidate> candidates) {
        System.out.println("=== Candidate Rankings ===");
        System.out.printf("%-30s %-10s%n", "Email", "Score");
        System.out.println("-----------------------------------------------");
        for (Candidate c : candidates) {
            System.out.printf("%-30s %-10.2f%n", c.getEmail(), c.getScore());
        }
    }
}