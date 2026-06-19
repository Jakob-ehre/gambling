package at.htlw.model;

import java.util.ArrayList;
import java.util.Collections;

public class DataHandling {
    private ArrayList<String> sentences = new ArrayList<>();

public void loadSentences(String s){
    String[] splits = s.split(",");
    Collections.addAll(sentences, splits);
}







    public ArrayList<String> getSentences() {
        return sentences;
    }
}
