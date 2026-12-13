package hust.soict.computerscience.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = "sample.txt"; // Path to a large file in OtherProjects root
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
            startTime = System.currentTimeMillis();
            StringBuffer outputStringBuffer = new StringBuffer();
            for (byte b : inputBytes) {
                outputStringBuffer.append((char) b);
            }
            String outputString = outputStringBuffer.toString();
            endTime = System.currentTimeMillis();
            System.out.println("Output length: " + outputString.length());
            System.out.println("NoGarbage (StringBuffer) time: " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.err.println("Could not read file \"" + filename + "\": " + e.getMessage());
        }
    }
}
