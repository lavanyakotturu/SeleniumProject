package dataProviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsingMultipleSetOfData {
	@Test(dataProvider="data")
	public void dataProviders_login(String un,String pswd) {
		System.out.println(un+pswd);
	}
	
	@DataProvider
	public Object[][] data(){
		Object[][] obj=new Object[3][2];
		obj[0][0]="Lavanya";
		obj[0][1]="lavanya@123";
		
		obj[1][0]="nandini";
		obj[1][1]="nandu";
		
		obj[2][0]="mounika";
		obj[2][1]="putti";
		
		return obj;		
	}
}
