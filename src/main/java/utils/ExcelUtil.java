package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static Workbook workbook;
    private static Sheet sheet;

    public static void loadExcel(String path, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public static String getSearchText(int row, int col) {
        return sheet.getRow(row).getCell(col).getStringCellValue();
    }

    public static void closeExcel() throws IOException {
        workbook.close();
    }
}
