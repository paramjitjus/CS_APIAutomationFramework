 package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="AllData")
	public String[][] AllDataProvider(){
		
		String fName = System.getProperty("user.dir")+"//TestData//TestData1.xlsx";
		int ttlRowCount =ReadExcelFile.getRowCount(fName, "Sheet1");
		int ttlColCount = ReadExcelFile.getColCount(fName, "Sheet1");
		
		String userData[][] =new String[ttlRowCount-1][ttlColCount];
		
		for(int rownum=1;rownum<ttlRowCount;rownum++)
		{
			for(int colnum =0;colnum<ttlColCount;colnum++)
			{
				userData[rownum-1][colnum] = ReadExcelFile.getCellValue(fName, "Sheet1", rownum, colnum);
			}
		}
		return userData;
		
	}
	@DataProvider(name="userNameData")
	public String[] userNameDataProvider(){
		
		String fName = System.getProperty("user.dir")+"//TestData//TestData1.xlsx";
		int ttlRowCount =ReadExcelFile.getRowCount(fName, "Sheet1");
		//int ttlColCount = ReadExcelFile.getColCount(fileName, "Sheet1");
		
		String userNameData[] =new String[ttlRowCount-1];
		
		for(int rownum=1;rownum<ttlRowCount;rownum++)
		{
				userNameData[rownum-1] = ReadExcelFile.getCellValue(fName, "Sheet1", rownum, 1);
			
		}
		return userNameData;
	}
}
