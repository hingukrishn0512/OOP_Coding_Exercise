import java.io.*;

class main26 {
    public static void main(String[] args) {
        int lines = 0, words = 0, chars = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(args[0]))) {

            String line;

            while ((line = br.readLine()) != null) {
                lines++;

                // count words
                String[] w = line.trim().split("\\s+");
                if (line.trim().length() > 0)
                    words += w.length;

                // count characters (including spaces)
                chars += line.length();
            }

            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}