package week9.part4;

import java.util.List;

abstract class TouristDataSource {

    String sourceName;

    TouristDataSource(String sn) {
        sourceName = sn;
    }

    abstract List<String> fetchData() throws DataSourceAccessException;
}

class DataSourceAccessException extends Exception {

    DataSourceAccessException(String message) {
        super(message);
    }
}