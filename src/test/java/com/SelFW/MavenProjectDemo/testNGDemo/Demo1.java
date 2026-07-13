package com.SelFW.MavenProjectDemo.testNGDemo;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo1 extends Base {
	
	@Test(description="Verify 1st TC", enabled =true, groups = "{smoke}, {regression}")
	public void test1() {
		
		System.out.println("This is 1st testcase");
		System.out.println(10/2);
		
	}
	
	@Test(description="Verify 2nd TC", priority =3, groups = "smoke")
	public void test2() {
		System.out.println("This is 2nd testcase");
	}
	@Test(description="Verify 3rd TC", priority =2, groups = "regression")
	public void test3() {
		
		System.out.println("This is 3rd testcase");
		System.out.println(10/2);
		
	}
	
	@Test(description="Verify 4th TC", priority =1, groups = "regression")
	public void test4() {
		System.out.println("This is 4th testcase");
	}
	
	
}
