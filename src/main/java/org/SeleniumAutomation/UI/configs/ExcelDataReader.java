package org.SeleniumAutomation.UI.configs;

import org.SeleniumAutomation.UI.utils.LogUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelDataReader {
    /**
     * Reads data from a specified Excel sheet and returns it as a 2D Object array.
     * The method handles different cell types by converting them to strings.
     * The first row is assumed to be the header and is skipped.
     *
     * @param filePath   The absolute or relative path to the Excel file.
     * @param sheetName  The name of the sheet from which to read data.
     * @return A 2D Object array containing the data from the Excel sheet.
     * @throws IOException if the file is not found or an I/O error occurs.
     */
    public static Object[][] readTestData(String filePath, String sheetName) throws IOException {
        LogUtils.info(ExcelDataReader.class, "Attempting to read data from Excel file: " + filePath);
        try (FileInputStream fileInputStream = new FileInputStream(new File(filePath)); Workbook workbook = new XSSFWorkbook(fileInputStream)) {
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                LogUtils.error(ExcelDataReader.class, "Sheet '" + sheetName + "' not found in the Excel file.", new Throwable());
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found.");
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            // Initialize a 2D array to store the data, skipping the header row
            Object[][] data = new Object[rowCount - 1][colCount];

            LogUtils.info(ExcelDataReader.class, "Found " + rowCount + " rows and " + colCount + " columns.");

            // Iterate through rows (starting from the second row to skip header)
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    // Handle different cell types
                    if (cell != null) {
                        switch (cell.getCellType()) {
                            case STRING:
                                data[i - 1][j] = cell.getStringCellValue();
                                break;
                            case NUMERIC:
                                if (DateUtil.isCellDateFormatted(cell)) {
                                    data[i - 1][j] = cell.getDateCellValue().toString();
                                } else {
                                    data[i - 1][j] = String.valueOf((int) cell.getNumericCellValue());
                                }
                                break;
                            case BOOLEAN:
                                data[i - 1][j] = String.valueOf(cell.getBooleanCellValue());
                                break;
                            case FORMULA:
                                data[i - 1][j] = cell.getCellFormula();
                                break;
                            default:
                                data[i - 1][j] = "";
                        }
                    } else {
                        data[i - 1][j] = "";
                    }
                }
            }
            LogUtils.info(ExcelDataReader.class, "Successfully read data from sheet: " + sheetName);
            return data;
        } catch (Exception e) {
            LogUtils.error(ExcelDataReader.class, "Failed to close file input stream.", e);
        }
        // Ensure resources are closed

        return new Object[0][0];
    }
}
