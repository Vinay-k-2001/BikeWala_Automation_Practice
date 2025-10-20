package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtilities {

    // Reading Excel
    public static String readExcelData(String readFileName, String sheetName, String headerName) throws IOException {
        String data = null;
        int headerIndex = -1;
        String filePath = System.getProperty("user.dir") + "\\testData\\"+ readFileName +".xlsx";

        FileInputStream readFile = new FileInputStream(filePath);
        XSSFWorkbook readWorkbook = new XSSFWorkbook(readFile);
        XSSFSheet readSheet = readWorkbook.getSheet(sheetName);
        XSSFRow readHeaderRow = readSheet.getRow(0);
        XSSFRow readDataRow = readSheet.getRow(1);

        DataFormatter formatter = new DataFormatter();

        for (int i = 0; i < readHeaderRow.getLastCellNum(); i++) {
            XSSFCell currentHeaderCell = readHeaderRow.getCell(i);
            if (formatter.formatCellValue(currentHeaderCell).equalsIgnoreCase(headerName)) {
                headerIndex = i;
                break;
            }
        }

        if (headerIndex != -1) {
            XSSFCell dataCell = readDataRow.getCell(headerIndex);
            data = formatter.formatCellValue(dataCell);
        }

        readWorkbook.close();
        readFile.close();

        return data;
    }

    // Writing Excel
    public static void writeExcelData(String writeFileName, String sheetName, int rowNumber, int colNumber, String value) throws IOException, InterruptedException {
        String filePath = System.getProperty("user.dir") + "\\testData\\"+ writeFileName +".xlsx";

        FileInputStream writeFile = new FileInputStream(filePath);
        XSSFWorkbook writeWorkbook = new XSSFWorkbook(writeFile);
       
        

        // Normalize the input sheet name
         //String normalizedSheetName = sheetName.trim();
         
         XSSFSheet writeSheet = writeWorkbook.getSheet(sheetName);
         
         if (writeSheet == null) {
 		    writeSheet = writeWorkbook.createSheet(sheetName);
 		    //System.out.println("Sheet created: " + sheetName);
 		} else {
 		    //System.out.println("Sheet already exists: " + sheetName);
 		}




        XSSFRow writeRow = writeSheet.getRow(rowNumber);
        if (writeRow == null) {
            writeRow = writeSheet.createRow(rowNumber);
        }

        XSSFCell writeCell = writeRow.createCell(colNumber);
        writeCell.setCellValue(value);

        writeFile.close(); // Close input stream before writing

        FileOutputStream outputStream = new FileOutputStream(filePath);
        writeWorkbook.write(outputStream);
        writeWorkbook.close();
        outputStream.close();
    }
    
    
    
    
    
    
    
    
    
}

