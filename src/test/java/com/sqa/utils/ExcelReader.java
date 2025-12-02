package com.sqa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

    // This method reads the Excel file and returns a list of rows
    // Each row is a Map where Key = Column Name (Header) and Value = Cell Value
    public static List<Map<String, String>> getData(String excelFilePath, String sheetName) throws IOException {
        
        List<Map<String, String>> dataList = new ArrayList<>();
        FileInputStream fis = new FileInputStream(new File(excelFilePath));
        
        // Open the Excel Workbook
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet(sheetName);
        
        // Get the header row (Row 0) to use as Keys
        Row headerRow = sheet.getRow(0);
        int totalCols = headerRow.getLastCellNum();

        // Loop through all other rows (starting from Row 1)
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row currentRow = sheet.getRow(i);
            Map<String, String> rowMap = new HashMap<>();

            for (int j = 0; j < totalCols; j++) {
                Cell cell = currentRow.getCell(j);
                String cellValue = "";
                
                // Convert all cell types to String to avoid errors
                if (cell != null) {
                    switch (cell.getCellType()) {
                        case STRING: cellValue = cell.getStringCellValue(); break;
                        case NUMERIC: cellValue = String.valueOf((int)cell.getNumericCellValue()); break;
                        default: cellValue = "";
                    }
                }
                // Put data in map: Key = Header Name, Value = Cell Value
                rowMap.put(headerRow.getCell(j).getStringCellValue(), cellValue);
            }
            dataList.add(rowMap);
        }
        
        workbook.close();
        fis.close();
        return dataList;
    }
}