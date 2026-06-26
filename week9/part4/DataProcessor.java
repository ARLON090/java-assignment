package week9.part4;

import java.util.List;

public interface DataProcessor {

    List<String> process(List<String> rawData)
            throws DataProcessingException;
}

class DataProcessingException extends Exception {

    DataProcessingException(String message) {
        super(message);
    }
}