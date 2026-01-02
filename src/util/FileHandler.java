// SID: 2229706
package util;
import model.Job;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    public static Job loadJobFromFile(String path) {
        List<String> skills = new ArrayList<>();
        String title = "";
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Title:")) {
                    title = line.replace("Title:", "").trim();
                } else if (line.trim().startsWith("-")) {
                    skills.add(line.replace("-", "").trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to read job file.");
        }
        return new Job(title, skills);
    }

    public static List<String> getCVFilePaths(String folderPathStr) {
        List<String> paths = new ArrayList<>();
        Path folderPath = Paths.get(folderPathStr);
        if (!Files.exists(folderPath) || !Files.isDirectory(folderPath)) {
            System.out.println("Invalid folder path: " + folderPath.toAbsolutePath());
            return paths;
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folderPath, "*.txt")) {
            for (Path entry : stream) {
                paths.add(entry.toString());
            }
        } catch (IOException e) {
            System.out.println("Error reading resume folder: " + folderPath);
        }
        return paths;
    }
}