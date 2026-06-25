package utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;

import java.io.InputStream;

public class ExcelUtil {

    public static String getData(String sheetName, int row, int col) {

        try {
            InputStream is = ExcelUtil.class.getClassLoader()
                    .getResourceAsStream("locationData.xlsx");

            XSSFWorkbook workbook = new XSSFWorkbook(is);

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                System.out.println("Sheet not found: " + sheetName);
                workbook.close();
                return "";
            }

            //KEY FIX
            DataFormatter formatter = new DataFormatter();

            String data = formatter.formatCellValue(
                    sheet.getRow(row).getCell(col)
            );

            workbook.close();

            return data;

        } catch (Exception e) {
            System.out.println("Excel read error: " + e.getMessage());
            return "";
        }
    }
}
