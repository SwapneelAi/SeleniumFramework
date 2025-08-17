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

public class BaseTest {
	
	@Test
	public void oneTestInBaseTest() {
        System.out.println("[oneTestIn_BaseTest] @Test -> Executing baseTestCase() method.");
	}
	
	@BeforeTest
    public void beforeTest_BaseTest() {
        System.out.println("[beforeTest_BaseTest] @BeforeTest -> Runs ONCE before ANY @Test methods inside the <test> tag in XML.");
    }
	
	@BeforeSuite
	public void beforeSuite_BaseTest() {
        System.out.println("[BaseTest] @BeforeSuite -> Runs ONCE before the ENTIRE SUITE (before any test class). Typically used for: setup reports, DB connection, config, etc.");
	}
	 
	@BeforeClass
	public void beforeClass_BaseTest() {
		System.out.println("\n--- BaseTest Class Start ---");
        System.out.println("[BaseTest] @BeforeClass -> Runs ONCE before FIRST @Test method of THIS CLASS.");
	}
	
	@BeforeMethod
	public void beforeMethod_BaseTest() {
        System.out.println("[BaseTest] @BeforeMethod -> Runs BEFORE EACH @Test method in THIS CLASS.");
	}
	
	@Test
	public void twoTestInBaseTest() {
		System.out.println("[twoTestIn_BaseTest] @Test -> Executing baseTestCase() method.");
	}
	
	@AfterMethod
    public void afterMethod_BaseTest() {
        System.out.println("[BaseTest] @AfterMethod -> Runs AFTER EACH @Test method in THIS CLASS.");
    }

    @AfterClass
    public void afterClass_BaseTest() {
        System.out.println("[BaseTest] @AfterClass -> Runs ONCE after all @Test methods in THIS CLASS are executed.");
        System.out.println("--- BaseTest Class End ---\n");
    }

    @AfterTest
    public void afterTest_BaseTest() {
        System.out.println("[BaseTest] @AfterTest -> Runs ONCE after ALL @Test methods inside the <test> tag in XML.");
    }

    @AfterSuite
    public void afterSuite_BaseTest() {
        System.out.println("[BaseTest] @AfterSuite -> Runs ONCE after the ENTIRE SUITE has finished execution. Typically used for: closing DB, flushing reports, cleanup.");
    }
		
}
