package TestLogin;


import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;
import java.io.IOException;

public class ExcelUtilit {

    XSSFWorkbook workbook;
    XSSFSheet sheet;

    public ExcelUtilit(String excelPath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(excelPath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getCellData(int rowNum, int colNum) {
        return sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }
}
