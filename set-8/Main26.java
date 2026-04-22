import java.io.*;

class Main26 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(args[0]));
        int lines=0, words=0, chars=0;

        String line;
        while((line=br.readLine())!=null){
            lines++;
            words += line.split(" ").length;
            chars += line.length();
        }

        br.close();
        System.out.println(lines+" "+words+" "+chars);
    }
}