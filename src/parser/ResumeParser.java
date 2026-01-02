// SID: 2229706
package parser;

import model.Candidate;
import model.Skill;

import java.io.*;
import java.util.*;

public class ResumeParser {
    public static List<Candidate> parseCandidates(List<String> filePaths) {
        List<Candidate> candidates = new ArrayList<>();

        for (String path : filePaths) {
            List<Skill> skills = new ArrayList<>();
            String email = "unknown@example.com"; // default fallback

            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();

                    // Extract email only before "|"
                    if (line.toLowerCase().startsWith("email:")) {
                        email = line.substring(6).split("\\|")[0].trim();
                    }

                    // Look for key skills
                    if (line.toLowerCase().contains("java")) skills.add(new Skill("Java", "Expert"));
                    if (line.toLowerCase().contains("python")) skills.add(new Skill("Python", "Intermediate"));
                    if (line.toLowerCase().contains("sql")) skills.add(new Skill("SQL", "Intermediate"));
                }
            } catch (Exception e) {
                System.out.println("Error parsing resume: " + path);
            }

            candidates.add(new Candidate(email, skills));
        }

        return candidates;
    }
}
