package ulpgc.software.application;

import ulpgc.software.model.Movie;

public class MovieDeserializer {

    static Movie fromTsv(String l) {
        return fromTsv(l.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(split[2], toInt(split[5]), toInt(split[7]));
    }

    private static int toInt(String s) {
        if(s.equals("\\N")) {return 0;}
        return Integer.parseInt(s);
    }
}
