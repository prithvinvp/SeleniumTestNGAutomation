package org.SeleniumAutomation.UI.configs;

import org.SeleniumAutomation.UI.utils.LogUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class JsonDataReader {
    /**
     * Reads data from a JSON file and returns it as a 2D Object array.
     * The JSON file is expected to contain a single array of objects.
     *
     * @param filePath The absolute or relative path to the JSON file.
     * @return A 2D Object array containing the data from the JSON file.
     * @throws IOException if the file is not found or an I/O error occurs.
     */
    public static Object[][] readTestData(String filePath) throws IOException {
        LogUtils.info(JsonDataReader.class, "Attempting to read data from JSON file: " + filePath);

        try {
            // Read the entire file content into a string
            String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));
            JSONArray jsonArray = new JSONArray(jsonContent);

            if (jsonArray.isEmpty()) {
                LogUtils.warn(JsonDataReader.class, "JSON file is empty.");
                return new Object[0][0];
            }

            // Get the keys from the first object to determine column count
            JSONObject firstObject = jsonArray.getJSONObject(0);
            int colCount = firstObject.length();

            // Use a list to store rows as they are processed
            List<Object[]> rows = new ArrayList<>();

            // Iterate through each JSON object in the array
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                Object[] rowData = new Object[colCount];

                // Get the keys from the current object in the same order as the first object
                Iterator<String> keys = firstObject.keys();
                int colIndex = 0;
                while (keys.hasNext()) {
                    String key = keys.next();
                    rowData[colIndex] = jsonObject.get(key).toString();
                    colIndex++;
                }
                rows.add(rowData);
            }

            LogUtils.info(JsonDataReader.class, "Successfully read " + rows.size() + " rows from JSON file.");

            // Convert the list of arrays to a 2D array
            return rows.toArray(new Object[0][0]);

        } catch (JSONException e) {
            LogUtils.error(JsonDataReader.class, "Error parsing JSON file: " + e.getMessage(),e);
        }

        return new Object[0][0];
    }
}
