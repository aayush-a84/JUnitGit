package variousConcepts;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import utilities.DriverFactory;

public class LearnLocators {
	
	WebDriver driver;
	
	@Before
	public void init () {
       	driver = DriverFactory.getDriver();	//make sure this is global in the class
       
       	driver.manage().deleteAllCookies();
       	driver.manage().window().maximize();
       	driver.get("https://objectspy.space/");
       	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); //slow up to 10
       	//we always use implicitly wait bc java executes very quickly, whereas browser has 
       	//many factors that slow it down: cookies/browser/pc/ram/internet/etc.
       	
	}
	@Test
	public void testLocators() throws InterruptedException {//use different elements to locate the web objects
	
	//NAME
		driver.findElement(By.name("firstname")).sendKeys("Selenium");	
	//ID
		driver.findElement(By.id("sex-0")).click();	
		
	//upload file using ID and sendkeys
		driver.findElement(By.id("photo")).sendKeys("/Users/Aayush/Documents/AdvancePortion_javaBook.pdf");
		//using sendkeys method for a file bc the attribute tag is an <input>
		//sendKeys wont work with any other tag other than <INPUT>
		
		//Interview Answer: We can use sendkeys to upload a file as long as the tag is INPUT
			//and we have to define the past of the file, along with the name and extension.
			//IF sendkeys isnt available because the tag is not input
			//you have to use the Robot class
		
	//Link Text Hyperlinks	
		//driver.findElement(By.linkText("OS-API Product FrontEnd")).click();
			//<a href starting tags always open up to a new URL
			//dont paste the hyperlink in the linkText, use the element name instead
		
		//driver.navigate().back();	//goes back one page, usually we never go backwards 
		//using this to go back to the first page to use this next link below
		
	//Partial Link Texts
		//driver.findElement(By.partialLinkText("TF-API")).click();	
		//easier to use when trying to avoid long strings of text
		//you can also use full links here as well, doesnt have to be partial. 
		//MAKE SURE WHEN YOU USE PARTIAL THAT IT IS 1 OF 1 AND A UNIQUE VALUE
			//use control+F to search within the DOM/inspect
			
	//CSS Selector
		//very few companies use this, maybe 20%. Check PPT for all syntax types
		driver.findElement(By.cssSelector("input#tool-2")).click();
			//Syntax: TagName#Value		Note:(#) represents ID
		driver.findElement(By.cssSelector("input[value = 'Automation Tester']")).click();
			//Syntax: TagName[attribute = ‘value’]
		//driver.findElement(By.cssSelector("a[href$=\'https://techfios.com/api-prod/api/\']")).click();		//CSS Link syntax: TagName[href$="value"]
		
	//XPath (XML Path language)
		//	/ -> starts from the root node
		//	// -> starts from current node
		//	@ -> selects attributes
		//	* -> matches any element node
		//	@* -> matches any attribute node
		
	//There is the Absolute XPath, which starts with a slash /
			//and a Relative XPath, which starts with a double slash //
		driver.findElement(By.xpath("html/body/div/div[2]/div[2]/form/div[10]/input")).sendKeys("isnt too bad");
		//this is the absolute path for LAST NAME box, node to node/start to end.
			//we usually DO NOT USE ABSOLUTE XPATH, this is bc any changes made to the 
			//XML code will push and shift the locations around leading to errors in the code
	
	//*****RELATIVE XPath: we will us this MOST of the time
		//Syntax: //Tag[@Attribute Node=‘Value’]
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("password123");
		
		//Search w/ Multiple attributes://Tag[@ Attribute Node =‘Value’ and @ Attribute Node =‘Value’ ]
		driver.findElement(By.xpath("//input[@id='name' and @class ='inputs']")).sendKeys("aayush");
			//you can use multiple and@ to narrow it down even futher and get 1 of 1
		
		//want to erase? lets change my name on the above function
		Thread.sleep(2000);	//3 second pause
		driver.findElement(By.xpath("//input[@id='name' and @class ='inputs']")).clear();
			//this will erase the box, if you dont do this the change will just be added
			//onto the previous input, and it will have both the old and new input instead
			//of just replacing the old input
		driver.findElement(By.xpath("//input[@id='name' and @class ='inputs']")).sendKeys("tofu");
		
		//Relative XPath for LINKS and TEXTS
		//Syntax: //Tag[text()=‘Value’] OR //Tag[contains(text(), ‘Value’)]
			//we will click: Link Text : Page Change
		//driver.findElement(By.xpath("//strong[text()='Link Test : Page Change']")).click();
			//remember text is the method(), so use the text associated w/the hyperlink
		
		//Syntax: //Tag[contains(text(), ‘Value’)] 
			//this is the second syntax option, it uses 2 Arguments
			//this one works like a partial link text, so it is MORE FLEXIBLE
		//driver.findElement(By.xpath("//strong[contains(text(), 'Link Test : New Page')]")).click();
			
		//Entering the date using relative XPath:
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("1991-08-27");
			//Even if the website shows mm/dd/yyyy, in Selenium you must type yyyy-mm-dd 
				//because that’s what the browser engine understands.
			//BUT if the site uses a regular text box or custom JavaScript calendar, then
				//you must send the date in the format the field expects (MM/dd/yyyy).
			//usually just flip it around to see which one works. 
		
		//Drop Down menu selection using XPath:
		driver.findElement(By.xpath("//select[@id='continents']/option[text()='North America']")).click();
			//Single slash / means go down one level from <select> root node to target 
			//the child elements inside the drop down, use text option with text() format
		//More Drop down options
		By dropDownField = By.xpath("//select[@id='selenium_commands']");
			//stored the xpath of the dropdown in a By Variable
		
		//MULTIPLE SELECTION: create an object of the select class 
		Select sel = new Select(driver.findElement(dropDownField));
		//sel.selectByVisibleText("Browser Commands"); this is a single select
		List<WebElement> options = sel.getOptions();
		for (WebElement option : options) {
			String optionText = option.getText();	//find visible text for each option
			sel.selectByVisibleText(optionText);	//select each option by text
			System.out.println("Selected Option: "+ optionText);
			//if dropdown only allows one selection, it will just move the selectiond through all
			//options and last one remains selcted. if its multi select they will stay selected. 
		}
	
	//Validating those Multiple Selections:
		for (WebElement option : options) {
			String expectedText = option.getText();	//locate text for each option
			sel.selectByVisibleText(expectedText);	//select that text
			
			//get the currently selected option
			WebElement selectedOption = sel.getFirstSelectedOption();
			
			//validate expected vs actual
			//This is is the assertEquals(string, object, object)
		Assert.assertEquals("Selected option text mismatch for:", expectedText, selectedOption.getText());
		}
		
	}
	@After
	public void tearDown() {
		//driver.close();	//shuts down focused driver
		//driver.quit();	//shuts down ALL drivers
		
	}
}
