import java.io.*;

public class ExceptionHandlingExample {
    public static void main(String[] args) {
        String filename = "data.txt";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            System.out.println("File ditemukan. Membaca isi file...");

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } 
        catch (FileNotFoundException e) {
            System.out.println("Error: File tidak ditemukan.");
        } 
        catch (IOException e) {
            System.out.println("Error: Terjadi kesalahan dalam proses I/O.");
        }
    }
}
