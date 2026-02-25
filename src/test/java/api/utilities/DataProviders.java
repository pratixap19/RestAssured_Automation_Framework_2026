package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="AllData")
	public String[][] AllDataProvider(){
		
		String fileName = System.getProperty("user.dir") + "//TestData//TestData.xlsx";
		int totalrowCount = ReadExcelFile.getRowCount(fileName, "Sheet1");
		int totalColCount = ReadExcelFile.getColCount(fileName, "Sheet1");
		
		String userData[][] = new String[totalrowCount-1][totalColCount];
		
		for(int rowNum=1; rowNum<totalrowCount;rowNum++) {
			
			for(int colNum=0;colNum<totalColCount;colNum++) {
				userData[rowNum-1][colNum] = ReadExcelFile.getCellValue(fileName, "Sheet1", rowNum, colNum);
			}
		}
		return userData;
	}
	
	@DataProvider(name="userNameData")
	public String[] userNameDataProvider(){
		
		String fileName = System.getProperty("user.dir") + "//TestData//TestData.xlsx";
		int totalrowCount = ReadExcelFile.getRowCount(fileName, "Sheet1");
		String userNamesData[] = new String[totalrowCount-1];
		
		for(int rowNum=1; rowNum<totalrowCount;rowNum++) {
			userNamesData[rowNum-1] = ReadExcelFile.getCellValue(fileName, "Sheet1", rowNum, 1);
		}
		return userNamesData;
	}
}
