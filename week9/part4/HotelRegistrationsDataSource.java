package week9.part4;

import java.util.List;

class AuthenticationFailedException extends DataSourceAccessException {

    AuthenticationFailedException(String message) {
        super(message);
    }
}

class HotelRegistrationsDataSource extends TouristDataSource {

    HotelRegistrationsDataSource() {
        super("Kathmandu Hotels Registrations");
    }

    @Override
    List<String> fetchData() throws DataSourceAccessException {

        if (sourceName.contains("Hotels") && Math.random() < 0.2) {
            throw new AuthenticationFailedException(
                    "Hotel API authentication failed! Did someone forget the password again?");
        }

        return List.of(
                "Hotel: Yak & Yeti, Guest: Lashang, NP",
                "Hotel: Annapurna, Guest: Alice Smith, AU");
    }

    public static void main(String[] args) {

        HotelRegistrationsDataSource h1 = new HotelRegistrationsDataSource();

        try {
            List<String> data = h1.fetchData();

            for (String s : data) {
                System.out.println(s);
            }

        } catch (DataSourceAccessException e) {
            System.out.println(e.getMessage());
        }
    }
}