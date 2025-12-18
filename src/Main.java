import java.io.*;

public class Main {
    public static void main(String[] args) {
        String [] names = {"Ismail","Abedh","Noman"};
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Ismail.txt"));
            writer.write("Hi , I am Hello world");
            for(String name:names){
                writer.write("\n"+name);
            }
            writer.close();
            BufferedReader reader = new BufferedReader(new FileReader("Ismail.txt"));
            String lines;
            while((lines = reader.readLine())!=null){
                System.out.println(lines);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}