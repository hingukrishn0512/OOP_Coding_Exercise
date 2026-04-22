import java.io.*;

class main27 {
    public static void main(String[] args) {

        try {
            // Writing to file
            BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));

            bw.write("1 Krishn 80\n");
            bw.write("2 Rahul 75\n");
            bw.write("3 Aman 90\n");

            bw.close();

            // Reading from file
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));

            String line;
            System.out.println("Student Records:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}