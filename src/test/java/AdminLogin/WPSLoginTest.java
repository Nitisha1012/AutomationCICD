package AdminLogin;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WPSLoginTest {
	public static WebDriver driver;
	
    @Test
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

    public static String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
	    TakesScreenshot ts = (TakesScreenshot)driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    String destinationPath = System.getProperty("user.dir") + File.separator + "reports" + File.separator + testCaseName + ".png";
	    File file = new File(destinationPath);
	    FileUtils.copyFile(source, file);
	    return destinationPath;
    }
}
