import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        String filename = "data.txt";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Halo! Ini adalah contoh teks yang ditulis ke file.\n");
            writer.write("Program ini membuat, menulis, dan membaca file di Java.");
            System.out.println("Teks berhasil ditulis ke " + filename);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
        }
    }
}
