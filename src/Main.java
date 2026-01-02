// SID: 2229706
import model.Candidate;
import model.Job;
import model.Skill;
import processor.JobMatcher;
import recruiter.RecruiterDashboard;
import util.FileHandler;
import parser.ResumeParser;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Candidate> allCandidates = new ArrayList<>();
        Job job = FileHandler.loadJobFromFile("data/job_description.txt");
        JobMatcher matcher = new JobMatcher(job);

        while (true) {
            System.out.println("\n******************************************************************");
            System.out.println("              WELCOME TO TRACKGENESIS CAREERS");
            System.out.println("******************************************************************");
            System.out.println("MAIN MENU:");
            System.out.println("Please select a choice:");
            System.out.println("1. Submit CV (Candidate)");
            System.out.println("2. View Candidate Rankings (Recruiter)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                String email;
                while (true) {
                    System.out.print("\nEnter your email: ");
                    email = scanner.nextLine().trim();
                    if (email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
                        break;
                    } else {
                        System.out.println("[X] Invalid email format. Please try again.");
                    }
                }

                System.out.print("\nEnter your skills (comma separated): ");
                String[] skillInputs = scanner.nextLine().split(",");

                List<Skill> skills = new ArrayList<>();
                for (String s : skillInputs) {
                    skills.add(new Skill(s.trim(), "Intermediate"));
                }

                Candidate candidate = new Candidate(email, skills);
                matcher.rankCandidates(Collections.singletonList(candidate));

                System.out.println("\n----- MATCH RESULT -----");
                if (candidate.getScore() == 0.0) {
                    System.out.println("[X] Based on your input, you have been unsuccessful in the selection.");
                    System.out.println("    Please try again another time.\n");
                } else {
                    System.out.println("   Thank you, your CV has been submitted.");
                    System.out.printf("Match Score: %.2f%%%n", candidate.getScore());
                    System.out.println("Skill Breakdown:");
                    for (String feedback : candidate.getSkillFeedback()) {
                        System.out.println("  " + feedback);
                    }
                    allCandidates.add(candidate);
                }

                System.out.println("\nPress Enter to return to the main menu...");
                scanner.nextLine();

            } else if (input.equals("2")) {
                List<String> resumePaths = FileHandler.getCVFilePaths("extra");
                List<Candidate> parsedCandidates = ResumeParser.parseCandidates(resumePaths);
                matcher.rankCandidates(parsedCandidates);
                allCandidates.addAll(parsedCandidates);
                allCandidates.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
                RecruiterDashboard.display(allCandidates);
                System.out.println("\nPress Enter to return to the main menu...");
                scanner.nextLine();

            } else if (input.equals("3")) {
                System.out.println("\nThank you for visiting TrackGenesis Careers!");
                break;
            } else {
                System.out.println("[X] Invalid choice. Please enter 1, 2 or 3.");
                System.out.println("Press Enter to return to the main menu...");
                scanner.nextLine();
            }
        }
    }
}