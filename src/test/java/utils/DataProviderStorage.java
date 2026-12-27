package utils;

import org.testng.annotations.DataProvider;

public class DataProviderStorage {

	@DataProvider (name= "negativeLoginData")
	public Object[][] loginData(){
		return new Object[][] {
                {"incorrectUsername","admin123","Invalid credentials"},
                {"Admin","incorrectPassword","Invalid credentials"},
			{"","", "required"},
			
		};
	} 
	@DataProvider (name= "externalLoginData")
	public Object[][] externalLoginData(){
		return new Object[][] {
			{"Admin","admin123"},				
		};
	}
	
	@DataProvider (name= "personalDetailsData")
	public Object[][] personalDetailsData(){
		return new Object[][] {			
			{"David", "Christopher", "Brown"}
		};
	}
}

