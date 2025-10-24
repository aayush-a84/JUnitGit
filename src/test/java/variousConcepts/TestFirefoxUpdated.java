package variousConcepts;

import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.DriverFactory;

public class TestFirefoxUpdated {
	
	static WebDriver driver;
	
	@BeforeClass
	public static void beforeMethod() {
		System.out.println("@BeforeClass");
	}
	@AfterClass
	public static void afterMethod() {
		System.out.println("@afterClass");
	}
	
	 //driver = DriverFactory.getDriver(); <- based on this
   
        /* Use the DriverFactory to get all of Firefox drivers and objects that we need and 
    		have been using (check 'LoginTestThatWorks' class or utilities package)
       	WebDriver driver = DriverFactory.getDriver()
    	driver = DriverFactory.getDriver();
        above one is the regular object format, active one has the Webdriver removed bc
        	we initialized it as a global object, removing the first part lets us link
        	the global and local ones together so one isnt preferred over the other bc same
	
	In the industry, test cases arent carried out like this in the main method,
		bc of human error factor, test cases are carried out by JUNIT instead
		SO WE WONT EVER USE THE MAIN METHOD IN TEST CASES, DELETE IT
		we use J Units annotations -> @ to tell the methods what to do
			@BeforeClass – Run once before any of the test methods in the class
			@Before – Run before @Test
			@Test – This is the test method to run
			@After – Run after @Test
			@AfterClass – Run once after all the tests in the class have been run
		How JUnit runs if you have MULTIPLE TESTS TO RUN:
			**BeforeClass> BEFORE> Test> After> BEFORE> Test> After> AfterClass
			You dont have to create this structure, it will run it automatically like this
			You DO NOT have the ability to run Tests in order, TEST RUN ORDER IS RANDOM
		Want to run an individual Test? Highlight the method name and click run
		If nothing is highlighted the entire class will run in random order
	REMEMBER: J UNIT CANNOT BE USED WITH STATIC METHODS, NONSTATIC ONLY
		*/
    
    //Lets make methods to do some of this work for us, mainly the stuff that doesnt change
    
	@Before
 	public void launchBrowser() {
    	System.out.println("@Before - launchBrowser");

 		//setting system property: Make sure geckodriver is on your PATH or set here explicitly
		driver = DriverFactory.getDriver();
			//always have this in the BEFORE test only in each test case. Necessity.
 		// Absolute path stated:
 		System.setProperty("webdriver.gecko.driver", "/Users/Aayush/Desktop/Selenium/geckodriver");
 		// relative path looks like this:
 		// System.setProperty("webdriver.gecko.driver", "drivers/geckodriver");
 		// doesnt work for some reason but this is the preferred mac syntax for relative
 		// on windows it will look like this:
 		// System.setProperty("webdriver.gecko.driver", "\\drivers\\geckodriver.exe");

 		// tells selenium where geckodriver is
 		// first part is the key (what it is), second part is the value (where it is)
 		// you can also put the value/location of the geckodriver in a folder in your
 		// project and set its location there as well, both works
 		// the version of selenium you have determines if you need this line or not,
 		// some versions include certain browsers JAR files, some dont.

 		
 		// go to your website
 		//driver.get("https://www.techfios.com/billing/?ng=admin/"); // site is down?
 		driver.get("https://groupme.com/");
 		
 		//implicitly wait will wait UP TO the defined amount of time FOR EACH line run
 			//so essentially each time we ask the driver to find an element
 			//meaning if it finds it faster it will run the code faster
 		//implicitly wait executes by finding the elements remotely (browser side)
 		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);//(unit,timeformat)
 			//industry standard is 60 seconds, but might vary to be slightly longer.
 			//This 5 seconds applies to ALL of the elements in the code
 			//but usually loading conditions arent great to use in QA environments
 			
 		//Environments: DEV, QA, Staging (CERT/certificate,CRT/certify,and RW/runway are same), 
 				//UAT (user acceptance testing), Production
 			//we do dont do major tests in the production env that involves data insertion, 
 				//only simple testing strategies like smoke/sanity
 		
 		// maximize window
 		driver.manage().window().maximize();// can do it whenever
 		// delete cookies
 		//driver.manage().deleteAllCookies();
 	}
 	
    @Test	//This is the placed on the method running the test, add JUnit to build path
    public void loginTest() {
    	System.out.println("@Test1 - Login");
    	//click login
		driver.findElement(By.name("Sign in")).click();

		// inspect the login box to get DOM/developer tools
		// find id="username",
		driver.findElement(By.id("usernameInput")).sendKeys("6825216862");
		//demo@techfios.com other website
		// By is a method bc its capital
		// sendKeys is to Insert information

		// inspect password element and enter password
		driver.findElement(By.id("passwordInput")).sendKeys("vikers"); // actual password
		// find enter and click sign in button
		driver.findElement(By.name("btn btn-primary")).click();


		try {
			Thread.sleep(10000); //pauses here for 6 seconds before next code, excep handle
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

	}
    //@Test
    public void negLoginTest() {	//use wrong login or wrong password
    	System.out.println("@Test2 - negLogin");
		// inspect the login box to get DOM/developer tools
		// find id="username",
		driver.findElement(By.id("username")).sendKeys("wrongdemo@techfios.com");
		// By is a method bc its capital
		// sendKeys is to Insert information

		// inspect password element and enter password
		driver.findElement(By.id("password")).sendKeys("558566"); 
		// find enter and click sign in button
		driver.findElement(By.name("login")).click();

		try {
			Thread.sleep(5000); // pauses here for 5 seconds before next code, excep handle
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

	}
    @After
	public void tearDown() {
    	System.out.println("@After - tearDown");

		driver.close(); 
			//close() method shall close ONLY the browser which is in focus. 
				//AND the active WebDriver instance.
		//driver.quit();
			//closes ALL the browsers, AND all the active WebDriver instances

	}
}
