package util;

import java.io.*;

public class FileManager {
    private static final String FILE = "reservations.csv";

    public static void save(String data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(data);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static BufferedReader read() throws IOException {
        return new BufferedReader(new FileReader(FILE));
    }
}
