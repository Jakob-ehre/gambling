package at.htlw.model;

import java.io.IOException;

public class MyModel {
    FileHandling fh = new FileHandling();
    DataHandling dh = new DataHandling();

    public void init()throws IOException {
        dh.loadSentences(fh.readSentences());
    }


}
