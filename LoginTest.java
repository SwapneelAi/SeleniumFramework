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

public class LoginTest {

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("[Login Test] @BeforeSuite -> Runs once before ALL tests in the suite");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("[Login Test] @BeforeTest -> Runs before ANY @Test methods inside <test> tag in XML");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("\n--- LoginTest Class Start ---");
        System.out.println("[Login Test] @BeforeClass  -> Runs once before FIRST @Test method in THIS class");
	}
	
	@BeforeMethod
	public void beforeMethod() {
        System.out.println("[Login Test] @BeforeMethod -> Runs before EACH @Test method");
	}

	@Test
	public void test1() {
        System.out.println("[Login Test] @Test -> Executing test1()");
	}
	
	@Test
	public void test2() {
		 System.out.println("[Login Test] @Test -> Executing test2()");
	}
	
	@Test
	public void test3() {
		System.out.println("[Login Test] @Test -> Executing test3()");
	}
	
	@AfterMethod
    public void afterMethod() {
        System.out.println("[Login Test] @AfterMethod -> Runs after EACH @Test method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("[Login Test] @AfterClass -> Runs once after ALL @Test methods in THIS class");
        System.out.println("--- LoginTest Class End ---\n");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("[Login Test] @AfterTest -> Runs after all @Test methods inside <test> tag in XML");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("[Login Test] @AfterSuite -> Runs once after ALL tests in the suite");
    }
}