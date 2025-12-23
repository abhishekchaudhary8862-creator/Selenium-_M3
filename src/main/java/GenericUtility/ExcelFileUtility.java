package GenericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
   public Workbook wb;

	
	//Fetch Data From Excel File 
	public String fetchDataFromExcelFile(String sheetname,int rowindex,int cellindex) throws EncryptedDocumentException, IOException {
		

		//Convert physical file to java file
		FileInputStream fis=new FileInputStream("./src/test/resources/Vtigertestdata.xlsx");
		wb = WorkbookFactory.create(fis);
	    String data =wb.getSheet(sheetname).getRow(rowindex).getCell(cellindex).toString();
	    return data;
	    
	    
	}

	//Write Back data to Excel file
public void writeBackDatatoExcelFile(String sheetname,int rowindex,int createcellindex,int cellindex,String value) throws EncryptedDocumentException, IOException {
		
		//Convert physical file to java file
				FileInputStream fis=new FileInputStream("./src/test/resources/Vtigertestdata.xlsx");
				wb = WorkbookFactory.create(fis);
			    Sheet sh = wb.getSheet(sheetname);
			   Row r= sh.getRow(rowindex);
			   r.createCell(createcellindex);
			   Cell c=r.getCell(cellindex);
			   c.setCellValue(value);
			   
			   FileOutputStream fos=new FileOutputStream("./src/test/resources/Vtigertestdata.xlsx");
			    wb.write(fos);
	}
	public void writeBackDatatoExcelFile(String sheetname,int rowindex,int cellindex) throws EncryptedDocumentException, IOException {
		
		//Convert physical file to java file
				FileInputStream fis=new FileInputStream("./src/test/resources/Vtigertestdata.xlsx");
				wb = WorkbookFactory.create(fis);
			    Sheet sh = wb.getSheet(sheetname);
			   Row r= sh.getRow(rowindex);
			   Cell c=r.getCell(cellindex);
			  
			   
			   FileOutputStream fos=new FileOutputStream("./src/test/resources/Vtigertestdata.xlsx");
			    wb.write(fos);
	}
	
	//Close the Excel sheet(WorkBook)
	public void closeExcelFile() throws IOException {
		wb.close();
	}
	


}
