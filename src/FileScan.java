import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class FileInspector {
    public static void main(String [] args) {
        ArrayList<String> lines = new ArrayList<>();
        JFileChooser chooser = new JFileChooser();

        File workingDirectory = new File(System.getProperty("user.dir"), "src");
        chooser.setCurrentDirectory(workingDirectory);

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION){
            System.out.print("No file selected. Exiting.");
            System.exit(0);
        }

        File selectedFile = chooser.getSelectedFile();

        try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.print("File not found: " + e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();

        }
        int lineCount = lines.size();
        int wordCount = 0;
        int charCount = 0;
        System.out.println("Total lines read: " + lines.size());

        for(String l:lines) {
            System.out.println(l);

            charCount = charCount + l.length();

            if(!l.trim().isEmpty()) {
                String[] words = l.trim().split("\\s+");
                wordCount = wordCount + words.length;
            }
        }
        System.out.println();
        System.out.println("File summary");
        System.out.println("File name: " + selectedFile.getName());
        System.out.println("Number of lines: " + lineCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of Characters: " + charCount);

    }
}
