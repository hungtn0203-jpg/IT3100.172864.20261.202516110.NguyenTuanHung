package hust.soict.computerscience.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) {
        String filename = "sample.txt"; // Path to a large file in OtherProjects root
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
            startTime = System.currentTimeMillis();
            String outputString = "";
            for (byte b : inputBytes) {
                outputString += (char) b;
            }
            endTime = System.currentTimeMillis();
            System.out.println("Output length: " + outputString.length());
            System.out.println("GarbageCreator (+) time: " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.err.println("Could not read file \"" + filename + "\": " + e.getMessage());
        }
    }
}
