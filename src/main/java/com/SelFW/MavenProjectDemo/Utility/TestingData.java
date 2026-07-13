package com.SelFW.MavenProjectDemo.Utility;

import org.testng.annotations.DataProvider;

import com.SelFW.MavenProjectDemo.Base.Browser;

public class TestingData  {
	@DataProvider(name = "InvalidCredentialsData")
	public String[][] createData(){
		return new String[][] {{"standard_user", "ABCD"},
			{"ABCD", "secret_sauce"},
			{"ABCD", "ABCD"}};
	}
}
