package variousConcepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;

public class LoginTestOlder {

	static WebDriver driver;	//create global static object
	static FirefoxOptions options;

	public static void main(String[] args) throws InterruptedException {

		// Explicit path to Firefox binary
		// alot of this is replaced after we made the DriverFactory class
		File pathToFirefox = new File("/Applications/Firefox.app/Contents/MacOS/firefox");
		FirefoxBinary firefoxBinary = new FirefoxBinary(pathToFirefox);// points to firefox
		options = new FirefoxOptions();	
		//options object, had to remove the "FirefoxOptions" in the front so it is
			//recognized as the same static global variable that we created in the class
			//this way its assigned to and recognized as the global variable
		
		//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
			//Everything above here, these objects are all made into the class driverFactory
			//which can be called using an object, much cleaner code
		
		options.setBinary(firefoxBinary);

		launchBrowser();
		loginTest();
		tearDown();
	}

	// Lets make methods to do some of this work for us, mainly the stuff that
	// doesnt change
	public static void launchBrowser() {
		// setting system property: Make sure geckodriver is on your PATH or set
		// explicitly
		// Absolute path stated:
		System.setProperty("webdriver.gecko.driver", "/Users/Aayush/Desktop/Selenium/geckodriver");
		// relative path looks like this:
		// System.setProperty("webdriver.gecko.driver", "drivers/geckodriver");
		// doesnt work for some reason but this is the preffered mac syntax for relative
		// on windows it will look like this:
		// System.setProperty("webdriver.gecko.driver", "\\drivers\\geckodriver.exe");

		// tells selenium where geckodriver is
		// first part is the key (what it is), second part is the value (where it is)
		// you can also put the value/location of the geckodriver in a folder in your
		// project and set its location there as well, both works
		// the version of selenium you have determines if you need this line or not,
		// some versions include certain browsers JAR files, some dont.

		driver = new FirefoxDriver(options);	//object defined here, but made global above

		// go to your website
		driver.get("https://www.techfios.com/billing/?ng=admin/"); // site is down?
		// maximize window
		driver.manage().window().maximize();// can do it whenever
		// delete cookies
		driver.manage().deleteAllCookies();
	}

	public static void loginTest() {
		// inspect the login box to get DOM/developer tools
		// find id="username",
		driver.findElement(By.id("username")).sendKeys("demo@techfios.com");
		// By is a method bc its capital
		// sendKeys is to Insert information

		// inspect password element and enter password
		driver.findElement(By.id("password")).sendKeys("558566"); // actual password
		// find enter and click sign in button
		driver.findElement(By.name("login")).click();

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // pauses here for 5 seconds before next code, add exception

	}
	public static void printTest () {
		System.out.println("GIT test 1");
		System.out.println("GIT test 2");
		System.out.println("GIT test 3");
		System.out.println("GIT test 4");
		System.out.println("GIT test 5");

	
	public static void tearDown() {
		// driver.close();
		driver.quit();
	}
}
