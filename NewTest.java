package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {
	
	@BeforeSuite
	public void beforeSuite_NewTest() {
		System.out.println("[New Test] @BeforeSuite -> beforeSuite_Newtest()");
	}
	
	@BeforeTest
	public void beforeTest_NewTest() {
		System.out.println("[New Test] @BeforeTest -> beforeTest_Newtest()");
	}
	
	@BeforeClass
	public void beforeClass_NewTest() {
		System.out.println("\n--- NewTest Class Start ---");
		System.out.println("[New Test] @BeforeClass -> beforeClass_Newtest()");
	}
	
	@BeforeMethod
	public void beforeMethod_NewTest() {
		System.out.println("[New Test] @BeforeMethod -> beforeMethod_Newtest()");
	}

	@Test
	public void testOne_NewTest() {
		System.out.println("[New Test] @Test -> testOne_NewTest()");
	}
	
	@Test
	public void testTwo_NewTest() {
		System.out.println("[New Test] @Test -> testTwo_NewTest()");
	}
	
	@AfterMethod
	public void afterMethod_NewTest() {
		System.out.println("[New Test] @AfterMethod -> afterMethod_NewTest()");
	}
	
	@AfterClass
	public void afterClass_NewTest() {
		System.out.println("[New Test] @BeforeClass -> beforeClass_Newtest()");
		System.out.println("\n--- NewTest Class End ---");
	}
	
	@AfterSuite
	public void afterSuite_NewTest() {
		System.out.println("[New Test] @AfterSuite -> afterSuite_Newtest()");
	}
	
	@AfterTest
	public void afterTest_NewTest() {
		System.out.println("[New Test] @AfterTest -> afterTest_Newtest()");
	}	
}