package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {



    // public static String getData(String sheetName, int row, int col) throws Exception{

    //     FileInputStream fis = new FileInputStream("src\\\\test\\\\resources\\\\orangeHRMData.xlsx");

    //     XSSFWorkbook wkbk = new XSSFWorkbook(fis);

    //     XSSFSheet sheet = wkbk.getSheet(sheetName);

    //      if (sheet == null) {
    //         throw new Exception("Sheet not found: " + sheetName);
    //      }

    //     if (sheet.getRow(row) == null) {
    //         throw new Exception("Row not found: " + row);
    //     }

    //     if (sheet.getRow(row).getCell(col) == null) {
    //         throw new Exception("Cell not found at column: " + col);
    //     }


    //     String value = sheet.getRow(row).getCell(col).getStringCellValue();

    //     wkbk.close();

    //     fis.close();

    //     return value;

    // }

    public static String getData(String sheetName, int row, int col) throws Exception {

    FileInputStream fis =
            new FileInputStream("src\\test\\resources\\orangeHRMData.xlsx");

    XSSFWorkbook workbook = new XSSFWorkbook(fis);

    XSSFSheet sheet = workbook.getSheet(sheetName);

    if (sheet == null) {
        throw new Exception("Sheet not found: " + sheetName);
    }

    if (sheet.getRow(row) == null) {
        throw new Exception("Row not found: " + row);
    }

    if (sheet.getRow(row).getCell(col) == null) {
        throw new Exception("Cell not found: " + col);
    }

    DataFormatter formatter = new DataFormatter();

    String value = formatter.formatCellValue(
            sheet.getRow(row).getCell(col));

    workbook.close();
    fis.close();

    return value;
}




}
