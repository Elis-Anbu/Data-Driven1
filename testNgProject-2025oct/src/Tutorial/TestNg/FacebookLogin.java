package Tutorial.TestNg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FacebookLogin {
WebDriver driver;
	
	@BeforeClass (alwaysRun = true)
	public void launch()
	{
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.facebook.com/");
	}
	
	@Test (priority = -2, description = "Title of the Page")
	public void getTitle()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test (priority = -1, invocationCount = 10)
	public void getCurrentUrl()
	{
		System.out.println(driver.getCurrentUrl());
	}
	
	@Test (priority = 0)
	public void verifyLoginPage()
	{
	WebElement emailField = driver.findElement(By.name("email"));
	emailField.sendKeys("ice.sanju@gmail.com");
	WebElement passwordField = driver.findElement(By.id("pass"));
	passwordField.sendKeys("12345678");
	
	}
	
	@Test(priority = 1, enabled = false)
	public void allLinks()
	{
		List<WebElement> aTags = driver.findElements(By.tagName("a"));
		System.out.println(aTags.size());
		for (WebElement aa:aTags)
		{
			System.out.println(aa.getText()+   " ---> "  +aa.getAttribute("href"));
		}
	}
	
	@Test (priority = 2, dependsOnMethods = "verifyLoginPage", alwaysRun = true)
	public void createNew()
	{
		WebElement createNewButton = driver.findElement(By.partialLinkText("Create new"));
		createNewButton.click();
	}
	
	@Test (priority = 3, dependsOnMethods = "createNew")
	public void createNewFields()
	{
		WebElement firstName = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div/div/div/div/div/input"));
		firstName.sendKeys("Tester");
		WebElement lastName = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div/div/div[2]/div/div/input"));
	    lastName.sendKeys("Selenium");        
		WebElement dayMenu = driver.findElement(By.cssSelector("select#day"));
	    Select daysSelect = new Select(dayMenu);
	    daysSelect.selectByIndex(3);
	    WebElement monthMenu = driver.findElement(By.cssSelector("select#month"));
	    Select monthSelect = new Select(monthMenu);
	    monthSelect.selectByValue("2");
	    WebElement yearMenu = driver.findElement(By.cssSelector("select#year"));
	    Select yearSelect = new Select(yearMenu);
	    yearSelect.selectByVisibleText("1999");
		WebElement maleButton = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[4]/span/span[2]/label/input"));
		boolean selected = maleButton.isSelected();
		if(selected!=true)
		{
			maleButton.click();
		}
		WebElement mobileText = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[6]/div/div/input"));
	    mobileText.sendKeys("98939 99399");
	    
	    WebElement passText = driver.findElement(By.xpath("/html/body/div/div/div[1]/div[2]/div/div[2]/div/div/div/form/div/div[8]/div/div/input"));
	    passText.sendKeys("123445");
	}
	
	@AfterClass (alwaysRun = true)
	public void close()
	{
		driver.quit();
	}


}
