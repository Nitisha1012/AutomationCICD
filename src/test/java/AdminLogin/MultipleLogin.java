package AdminLogin;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleLogin {
	static WebDriver driver;
	
	@Test(dataProvider = "getData")
	public static void  webLogin( String username, String password , String accessId) throws InterruptedException, IOException {
	    
		
        // Load properties
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//Resources//GlobalData.properties");

        prop.load(fis);

        String browserName = System.getProperty("browser") != null
                ? System.getProperty("browser")
                : prop.getProperty("browser");
        System.out.println("Browser selected: " + browserName);

        // CHROME
        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        // FIREFOX ✅ (Proper setup)
        else if (browserName.equalsIgnoreCase("firefox")) {
        	System.setProperty("webdriver.gecko.driver","C:\\Users\\Workpulse\\eclipse-workspace"); // Suppress Firefox logs
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        // EDGE
        else if (browserName.equalsIgnoreCase("edge")) {
        	System.setProperty("webdriver.edge.driver","C:\\Users\\Workpulse\\eclipse-workspace\\msedgedriver.exe");
            //WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();
		  driver.get("https://opssite.workpulse.com");
		  Thread.sleep(3000);
		  driver.findElement(By.id("username")).sendKeys(username);
		  driver.findElement(By.id("password")).sendKeys(password);
		  driver.findElement(By.id("accessid")).sendKeys(accessId);
		  Thread.sleep(3000);
		  driver.findElement(By.id("loginbtn")).click();
		  Thread.sleep(3000);		  
		
	}

	@DataProvider
	 public Object[][] getData() {
		
		Object data [][] = new Object[2][3];
		data [0][0] = "Nitisha";
		data [0][1] = "QAtest123!";
		data [0][2] = "4444";
		
		data [1][0] = "admin@workpulse.com";
		data [1][1] = "wp4321";
		data [1][2] = "Global";
		return data;
			
	}
	

}
