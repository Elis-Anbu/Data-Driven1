package Tutorial.TestNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RediffLogin {
	WebDriver driver;
  @BeforeClass
  public void registrationpage() {
       driver = new ChromeDriver();

       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

      driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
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

@Test(priority=0, alwaysRun=true)
      public void registrationfield(){
      driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("Elis");

      
      driver.findElement(By.xpath("//input[contains(@name,'login')]")).sendKeys("elisdemo123");

      
      driver.findElement(By.xpath("//input[contains(@value,'Check availability')]")).click();
      //Thread.sleep(2000);
}
      @Test(priority=1,dependsOnMethods="registrationfield",alwaysRun=true)
      public void details()
      {
      driver.findElement(By.xpath("//input[contains(@name,'passwd')]")).sendKeys("Password@123");
      driver.findElement(By.xpath("//input[contains(@name,'confirm_passwd')]")).sendKeys("Password@123");

      
      driver.findElement(By.xpath("//input[contains(@name,'altemail')]")).sendKeys("elis.test@gmail.com");

      
      driver.findElement(By.xpath("//input[contains(@name,'mobno')]")).sendKeys("9876543210");

     
      Select day = new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]")));
      day.selectByVisibleText("17");

      Select month = new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]")));
      month.selectByVisibleText("OCT");

      Select year = new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]")));
      year.selectByVisibleText("1998");

      
      driver.findElement(By.xpath("//input[@value='f']")).click();  // f = female, m = male

      
      Select country = new Select(driver.findElement(By.xpath("//select[contains(@name,'country')]")));
      country.selectByVisibleText("India");

      
      Select city = new Select(driver.findElement(By.xpath("//select[contains(@name,'city')]")));
      city.selectByVisibleText("Chennai");

      
      WebElement heading = driver.findElement(By.xpath("//b[contains(text(),'Create a Rediffmail account')]"));
      System.out.println("Page heading is: " + heading.getText());
      }
      
     // Thread.sleep(5000);

     @AfterClass(enabled=false)
     public void close() {
      driver.quit();
  }

  }

