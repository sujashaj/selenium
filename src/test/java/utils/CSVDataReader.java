package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CSVDataReader {

    public static List<Map<String, String>> getTestData(String filePath) {
        List<Map<String, String>> testData = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String[] headers = null;

            // Read header row
            if ((line = br.readLine()) != null) {
                headers = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
            }

            // Read data rows
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                Map<String, String> rowData = new HashMap<>();

                for (int i = 0; i < headers.length && i < values.length; i++) {
                    String header = headers[i].trim();
                    String value = values[i].trim();
                    // Remove leading/trailing quotes if present
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        value = value.substring(1, value.length() - 1);
                    }
                    rowData.put(header, value);
                }

                testData.add(rowData);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return testData;
    }

    // Helper method to get specific test data
    public static Object[][] getTestDataForDataProvider(String filePath) {
        List<Map<String, String>> testData = getTestData(filePath);
        Object[][] data = new Object[testData.size()][1];

        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }

        return data;
    }
}