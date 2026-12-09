package utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvDataReader {

    public static Object[][] readCsv(String relativeFilePath) {
        File file = new File(relativeFilePath);

        if (!file.exists()) {
            file = new File("src/test/resources/" + relativeFilePath);
        }

        List<Object[]> data = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line = reader.readLine();

            if (line == null) {
                throw new IllegalArgumentException("CSV file is empty: " + file.getPath());
            }

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] values = parseCsvLine(line);

                if (values.length < 4) {
                    throw new IllegalArgumentException(
                            "CSV row must contain 4 columns: username,password,expectedResult,expectedMessage");
                }

                data.add(new Object[] {
                        values[0].trim(),
                        values[1].trim(),
                        values[2].trim(),
                        values[3].trim()
                });
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to read CSV file: " + file.getAbsolutePath(), e);
        }

        return data.toArray(new Object[0][0]);
    }

    private static String[] parseCsvLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);

            if (character == '"') {
                insideQuotes = !insideQuotes;
            } else if (character == ',' && !insideQuotes) {
                values.add(value.toString());
                value.setLength(0);
            } else {
                value.append(character);
            }
        }

        values.add(value.toString());
        return values.toArray(new String[0]);
    }
}