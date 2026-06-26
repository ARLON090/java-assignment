package week9.part4;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class EmptyDataException extends DataProcessingException {

    EmptyDataException(String message) {
        super(message);
    }
}

class UniqueVisitorCounter implements DataProcessor {

    @Override
    public List<String> process(List<String> rawData) throws DataProcessingException {

        if (rawData.isEmpty()) {
            throw new EmptyDataException("No raw data to process! Did all tourists go missing?");
        }

        Map<String, String> map = new HashMap<>();

        for (String data : rawData) {
            String name = data.split(",")[0]
                    .replace("Visitor: ", "")
                    .replace("Guest: ", "");
            map.put(name, "1");
        }

        return List.of("Unique Visitors: " + map.size());
    }

    public static void main(String[] args) {

        UniqueVisitorCounter c1 = new UniqueVisitorCounter();

        try {
            System.out.println(c1.process(List.of()));
        } catch (DataProcessingException e) {
            System.out.println(e.getMessage());
        }

        List<String> data = List.of(
                "Visitor: John Doe, USA",
                "Guest: Ram Thapa, NP",
                "Visitor: John Doe, USA");

        try {
            System.out.println(c1.process(data));
        } catch (DataProcessingException e) {
            System.out.println(e.getMessage());
        }
    }
}