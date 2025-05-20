package AdminLogin;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import freemarker.core.ReturnInstruction.Return;
import io.github.bonigarcia.wdm.WebDriverManager;


public class WPSlogin {
	static WebDriver driver;
	
@Test()
	@Parameters({"BaseUrl","username","password","accessId"})
	public static WebDriver webLogin(String BaseUrl, String username, String password , String accessId) throws InterruptedException {
	
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		  driver.get(BaseUrl);
		  Thread.sleep(3000);
		  driver.findElement(By.id("username")).sendKeys(username);
		  driver.findElement(By.id("password")).sendKeys(password);
		  driver.findElement(By.id("accessid")).sendKeys(accessId);
		  Thread.sleep(3000);
		  driver.findElement(By.id("loginbtn")).click();
		  Thread.sleep(3000);
		return driver;
		  
		
		
	}

	@DataProvider
	 public Object[][] getData() {
		
		Object data [][] = new Object[2][3];
		data [0][0] = "Nitisha";
		data [0][1] = "QAtest123#";
		data [0][2] = "4444";
		
		data [1][0] = "admin@workpulse.com";
		data [1][1] = "wp4321";
		data [1][2] = "Global";
		return data;
			
	}
	
public static String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
	
	
	TakesScreenshot ts = (TakesScreenshot)driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	File file = new File(System.getProperty("user.dir")+"//reports"+ testCaseName + ".png");
	FileUtils.copyFile(source, file);

	return System.getProperty("user.dir")+"//reports"+ testCaseName + ".png";
}
	
	
	  
}
