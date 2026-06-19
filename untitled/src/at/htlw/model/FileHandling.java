package at.htlw.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileHandling {
    public String readSentences() throws IOException {
        StringBuilder sb = new StringBuilder();
        String s;
        try (BufferedReader br = new BufferedReader(new FileReader("src/at/htlw/model/Sentences.txt"))) {
            while ((s = br.readLine()) != null) {
                sb.append(s).append(",");
            }
        }
        return sb.toString();
    }
}
