import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Lab_12_File_Away {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        int status = chooser.showOpenDialog(null);

        if (status == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();
            String fileName = file.getName();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try {
                Scanner fileScanner = new Scanner(file);

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    lineCount++;
                    charCount += line.length();

                    String[] words = line.split("\\s+");
                    if (line.length() > 0) {
                        wordCount += words.length;
                    }
                }

                fileScanner.close();

                System.out.println("File Name: " + fileName);
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
            }

        } else {
            System.out.println("No file selected.");
        }
    }
}