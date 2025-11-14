package ro.dorobantiu;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void extractWords(String inputFilePath, String outputFilePath) {
        try {
            java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(inputFilePath));

            java.util.Set<String> wordSet = new java.util.TreeSet<>();

            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split("\\W+");
                for (String w : tokens) {
                    if (!w.isEmpty()) {
                        wordSet.add(w.toLowerCase());
                    }
                }
            }

            br.close();

            java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(outputFilePath));
            for (String word : wordSet) {
                bw.write(word);
                bw.newLine();
            }
            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
