package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders
{
	@DataProvider(name="LoginData")
public String[][] getdata() throws IOException
{
	String Path = "C:\\Users\\Dell\\eclipse-workspace\\OpencartV1\\testData\\Opencart TestDAta.xlsx";
	
	ExcelUtilities xlutil = new ExcelUtilities(Path); // creating object for excel util and storing excel data in excelutilis
	//we need get total number of rows and col from excel the same will be created in dataprovider
	//also to interact with cel values
	int totalrows=xlutil.getRowCount("Sheet1");
	int totalcols=xlutil.getCellCount("Sheet1", 1);
	
	String logindata[][]= new String[totalrows][totalcols]; //created for 2dimensinal array which can store data
	for(int i=1;i<totalrows;i++)//here i=1 bcos ignoring header
	{
		for(int j=0;j<totalcols;j++) //j=0 bcos we need col from start. array starts from 0 always
		{
			logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j); 
			// i-1 we need to store from first cell [i=1 then i-1 = 0, value stores from array0
		}
	}
	
	return logindata;
}
}
