package LambdaTestDemo.LambdaTestDemo;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class testLambda {
	
		public String username = "kovuriharshitha";
		public String accesskey = "LT_BosXQbH3TZhJVSkGKbBksp3ieLKcysY7iLDZn6fPKzYjN4k";
		//public static RemoteWebDriver driver = null;
		String hubURL = "https://" + username + ":" + accesskey + "@hub.lambdatest.com/wd/hub";
		boolean status = false;
		WebDriver driver;
		
		@SuppressWarnings("deprecation")
		@BeforeClass
		public void setUp() throws Exception {
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("browserName","Chrome");
		capabilities.setCapability("version","122");
		capabilities.setCapability("platform", "Windows 10");
		capabilities.setCapability("build","SampleBuild1");
		capabilities.setCapability("name", "SampleTest1");
		System.out.println(username) ;
		System.out.println(accesskey) ;
		System.out.println("Driver initialized:" + driver);
		try 
		{
		driver = new RemoteWebDriver(new URL(hubURL),capabilities);

		}
		catch(MalformedURLException e) 
		{
		System.out.println("Invalid grid URL");
	} 
		catch(Exception e)
		{
			System.out.println(e.getMessage());

		}
		}

		@Test
		public void testScenarioOne() throws InterruptedException {
			//WebDriver driver = new ChromeDriver();
		driver.get("https://www.lambdatest.com/selenium-playground/");
		driver.findElement(By.xpath("//a[normalize-space()= 'Simple Form Demo' ]")).click();
		String text="Welcome to Lambda test";
		WebElement textbox=driver.findElement(By.xpath("//input[@id='user-message']"));
		textbox.sendKeys(text);
		Thread.sleep(200);
		String actualText=driver.findElement(By.xpath("//p[@id='message']")).getText();
		Assert.assertEquals (text, actualText, "The texts from actText and text do not match!");
		}
@Test	
public void testScenarioTwo() throws InterruptedException{
	driver.get("https://www.lambdatest.com/selenium-playground/");
    driver.findElement(By.xpath("//a[normalize-space()= 'Drag & Drop Sliders']")).click();
    Thread. sleep(200);
int targetValue=95;
WebElement slider = driver.findElement(By.xpath("//input [@type=' range' and @value= '15']")) ;
int currentValue=15; 
double valueRange=100.0;
int totalwidth=slider.getSize().getWidth();
System.out println("totalwidth:" +totalWidth);
double percentage=(double) (tragetValue - currentValue)/valueRange;
System.out.println("percentage: " +percentage);
int xOffset=(int) (totalwidth*percentage);
System.out.println("xOffset:" +Offset);
int adjustXoffset=x0ffset - 185;
// Locate the element that displays the current slider value
WebElement output = driver. findElement(By.id("range"));

Actions act = new Actions (driver);
act. dragAndDropBy(slider, adjustXOffset, 0). perform();
Thread.sleep(400);
string actvalue=driver.findElement(By.xpath("//output [@id='rangeSuccess']")).getText();
Assert.assertEquals(actvalue,String.valuef(tragetValue),"The slider value did not update correctly");
}

	}



