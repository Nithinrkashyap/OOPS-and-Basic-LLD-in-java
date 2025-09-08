package Library_management_system;

import java.util.ArrayList;
import java.util.List;

class Readingclub {
    String clubName;
    List<Reader> Readers  ;

    Readingclub(String clubName){
        this.clubName = clubName;
        this.Readers = new ArrayList<>();
    }

    void addReaders(Reader reader){
       this.Readers.add(reader);
    }
}
