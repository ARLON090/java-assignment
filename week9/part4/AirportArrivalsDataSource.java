package week9.part4;

import java.util.List;

class ConnectionLostException extends DataSourceAccessException {

    ConnectionLostException(String message) {
        super(message);
    }
}

class AirportArrivalsDataSource extends TouristDataSource {

    AirportArrivalsDataSource() {
        super("Tribhuvan Airport Arrivals");
    }

    @Override
    List<String> fetchData() throws DataSourceAccessException {

        if (sourceName.contains("Tribhuvan") && Math.random() < 0.3) {
            throw new ConnectionLostException("Airport data connection lost! Maybe a pigeon sat on the antenna?");
        }

        return List.of(
                "Visitor: John Doe, USA",
                "Visitor: Emily White, UK");
    }

    public static void main(String[] args) {

        AirportArrivalsDataSource a1 = new AirportArrivalsDataSource();

        try {
            List<String> data = a1.fetchData();

            for (String s : data) {
                System.out.println(s);
            }

        } catch (DataSourceAccessException e) {
            System.out.println(e.getMessage());
        }
    }
}