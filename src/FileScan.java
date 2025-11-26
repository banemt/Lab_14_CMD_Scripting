import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileScan {
    public static void main(String[] args) {

        File selectedFile;

        if (args.length > 0) {
            selectedFile = new File(args[0]);
            if (!selectedFile.exists()){
                System.out.println("File " + args[0] + " not found.");
                return;
            }
        } else {
            JFileChooser chooser = new JFileChooser("src");
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }
        int wordCount = 0;
        int lineCount = 0;
        int characterCount = 0;
        Path file = selectedFile.toPath();

        try {

            System.out.println("File contents: ");

            // Word count
            for (String line : Files.readAllLines(file)) {
                lineCount++;
                System.out.println(lineCount + ". " + line);

                if (!line.isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }
                // Character count
                characterCount += line.length();
            }
            // Summary Report
            System.out.println("Summary Report: ");
            System.out.println("File Name: " + selectedFile.getName());
            System.out.println("Number of Lines: " + lineCount);
            System.out.println("Word Count: " + wordCount);
            System.out.println("Character Count: " + characterCount);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}