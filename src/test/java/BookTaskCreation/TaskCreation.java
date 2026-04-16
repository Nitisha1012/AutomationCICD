package BookTaskCreation;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import java.util.Random;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import AdminLogin.WPSlogin;

public class TaskCreation {
	
	public static WebDriver driver;
	public static Random rnd = new Random();
	public static int value = rnd.nextInt(1,50);
	public static String taskName = "Test_BookTask by Automation" + Integer.toString(value);
	public static ExtentReports extent;
	
	@Test
	@Parameters({"BaseUrl","username","password","accessId"})
	public static void setup(String BaseUrl, String username, String password , String accessId) throws InterruptedException {

		driver  = WPSlogin.webLogin(BaseUrl,username,password,accessId);
		Thread.sleep(3000);		
		
		driver.findElement(By.xpath("//button[text()='My Apps']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[text()='Admin']//parent::div[@class=\"app-name-container\"]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='Book']")).click();
		Thread.sleep(2000);

	}
	
	@Test(dependsOnMethods = "addQuestion_validation")
	//@Test(enabled = false)
	//@Test(groups = "smoke")
	//@Test(priority = 1)
	public static void Tasklist() throws InterruptedException {

		driver.get("https://opssite.workpulse.com/AdminMD#booktask");
		WebElement frame = driver.findElement(By.id("webViewFrame"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@class=\"dx-texteditor-input\"])[1]")).sendKeys(taskName);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//td[text() = \""+taskName+"\"]")).click();
		Thread.sleep(2000);
		System.out.println("Task Name: " +taskName);
	}

	//@Test(enabled = false)
	@Test(dependsOnMethods = "setup")
	public static void addTask() throws InterruptedException {

		WebElement frame = driver.findElement(By.id("webViewFrame"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@class = \"btn btn-outline-header ng-scope\"]")).click();
		Thread.sleep(3000);
//		  Random rnd = new Random();
//		  int value = rnd.nextInt(1,50);
//
//		 String taskName = "BookTask by Automation" + Integer.toString(value);

		driver.findElement(By.id("taskName")).sendKeys(taskName);
		
		driver.findElement(By.id("select_value_label_0")).click();//Add general task
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[@class=\"md-text ng-binding\" and text()='Shift']//parent :: md-option[@class=\"ng-scope md-ink-ripple\"]")).click();//select shift
		//driver.findElement(By.xpath("//div[@class=\"md-text ng-binding\" and text()='General']")).click();//Select general Task

		driver.findElement(By.id("select_value_label_1")).click();//click on category label
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Dining Room' and @class=\"md-text ng-binding\"]//parent :: md-option[@class=\"ng-scope md-ink-ripple\"]")).click();//select category
		Thread.sleep(2000);
		
//		driver.findElement(By.id("select_value_label_2")).click();//click on select label
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//div[text()='Food Safety']")).click();//Select label
//		Thread.sleep(2000);
			
		driver.findElement(By.xpath("(//*[@class = \"selectionBox text-truncate\"])[1]")).click();//click on select role
		Thread.sleep(8000);
	
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(4000));

		WebElement iframe = driver.findElement(By.xpath("//*[@id='manageRolesIframe']"));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe));
		
		WebElement iframe2 = driver.findElement(By.id("iframewpapp"));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe2));
		
		driver.findElement(By.id("role125")).click();//select role
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class=\"btn justify-content-start me-2 btn-secondary\" and text()='Update']")).click();//update role
		Thread.sleep(2000);
		
		driver.navigate().back();
		Thread.sleep(2000);
			
		//WebElement frame1 = driver.findElement(By.id("webViewFrame"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		
		WebElement location = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[1]/div[5]/div[1]/div[2]/div[2]/div[2]/div/div"));
		wait.until(ExpectedConditions.elementToBeClickable(location));
		Thread.sleep(3000);
		location.click();//click on select Location
		Thread.sleep(3000);
		
		WebElement iframe3 = driver.findElement(By.id("manageLocationsIframe"));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe3));
		
		WebElement iframe4 = driver.findElement(By.id("iframewpapp"));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe4));
		Thread.sleep(2000);

		//driver.findElement(By.xpath("//input[@placeholder=\"Search Location\"]")).click();

		//driver.findElement(By.xpath("//input[@placeholder=\"Search Location\"]")).sendKeys("QSR Location 10");

		driver.findElement(By.xpath("//label[text()=\" ROS location 12\"]//parent:: div[@class=\"d-flex w-100\"]")).click();//select location
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@class=\"btn done-btn\"]")).click();//update location
		Thread.sleep(3000);
		
		driver.navigate().back();
		Thread.sleep(000);
		
		//WebElement frame1 = driver.findElement(By.id("webViewFrame"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"mainPage\"]/div[5]/div[1]/div[1]/div/div/md-switch")).click();//inactive task
		Thread.sleep(2000);
	   
		driver.findElement(By.xpath("//button[@class='btn btn-outline-header' and text()='Save']")).click();//click on save

		wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//span[@class = 'md-toast-text ng-binding']"))));
//		String toastmessage = driver.findElement(By.xpath("//span[@class = 'md-toast-text ng-binding']")).getText();
//		System.out.println(toastmessage);

		  }
	@Test(dependsOnMethods = "addTask")
	public static void addTask_validation() throws InterruptedException {
		String toastmessage = driver.findElement(By.xpath("//span[@class = 'md-toast-text ng-binding']")).getText();
		System.out.println(toastmessage);
	    Assert.assertEquals(toastmessage, "Task created successfully.");
	Thread.sleep(3000);
	}
	
	@Test(dependsOnMethods = "addTask_validation")
	//@Test(enabled = false)
	public static void addGroup() throws InterruptedException {

		driver.findElement(By.xpath("//*[@class=\"btn btn-outline-header\" and text() ='Add Group']")).click();
		Thread.sleep(1000); 
		driver.findElement(By.id("groupName")).sendKeys("Automation group");
		driver.findElement(By.xpath("//div[text() = 'None']//ancestor::md-select-value[@class=\"md-select-value\"]")).click();//click on select equipment
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//div[@class=\"md-select-menu-container md-active md-clickable\"]//div[@class = \"md-text ng-binding\" and text() = \"Coke Cooler\"]")).click();//select equipment
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("//*[@class=\"btn btn-outline-header\"and text() ='Update']")).click();

		Thread.sleep(3000);
	}
	
	@Test(dependsOnMethods = "addGroup")
	public static void addGroup_validation() throws InterruptedException {
		String toastmessage = driver.findElement(By.xpath("//span[@class = 'md-toast-text ng-binding']")).getText();
		System.out.println(toastmessage);
	    Assert.assertEquals(toastmessage, "Task updated successfully.");
	Thread.sleep(3000);
	}


	//@Test(enabled = false)
	@Test(dependsOnMethods = "addGroup_validation")
	public static void groupScheduleRC() throws InterruptedException {

		//rucurring full time schedule

		driver.findElement(By.xpath("(//*[@class=\"cursor-pointer\"])[1]")).click();//click on schedule button
		Thread.sleep(3000);
		driver.findElement(By.id("scheduleEnable")).click(); // enable schedule
		Thread.sleep(2000);
		
		WebElement e1 = driver.findElement(By.id("recurringSelect"));
		Select s1 = new Select(e1);
		e1.click();
		s1.selectByVisibleText("Recurring");


		Thread.sleep(3000);
		
		//driver.findElement(By.xpath("//div[text()='Recurring']")).click(); //Select recurring
		//driver.findElement(By.id("select_option_58")).click(); //Select one time

		driver.findElement(By.xpath("//md-radio-button[@aria-label=\"Full Day\"]")).click();
		Thread.sleep(3000);
	
		//next 15 day's date
		SimpleDateFormat sdf = new SimpleDateFormat("MMM-dd-yy");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date()); // Using today's date
        String startdate = sdf.format(c.getTime());
        System.out.println("Group Schedule Start Date: "+startdate);
        
        c.add(Calendar.DATE, 10); // Adding 10 days
        
        String enddate = sdf.format(c.getTime());
        System.out.println("Group Schedule End Date: "+enddate);
       
		driver.findElement(By.xpath("(//input[@ng-model=\"vm.groupStartDate\"])[1]")).sendKeys(startdate); // Start date
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@ng-model=\"vm.groupEndDate\"])[1]")).sendKeys(enddate); //End date
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("(//button[@class ='btn fs-14 fw-500' and text() = 'Save'])[1]")).click();
		Thread.sleep(2000);
		System.out.println("Group scheduled successfully.");
		Thread.sleep(3000);	
	}
	
	//@Test(dependsOnMethods = "groupScheduleRC")
	@Test(enabled = false)
	public static void groupScheduleoOT() throws InterruptedException {
		

		driver.findElement(By.xpath("//button[text()=\"Add Group\"]")).click(); // Add group
		driver.findElement(By.xpath("(//*[@class=\"cursor-pointer\"])[1]")).click();//click on schedule button
		Thread.sleep(3000);
		driver.findElement(By.id("scheduleEnable")).click(); // enable schedule
		Thread.sleep(2000);
		driver.findElement(By.id("select_value_label_5")).click();
		Thread.sleep(3000);

		//driver.findElement(By.id("select_option_57")).click(); //Select recurring
		driver.findElement(By.id("select_option_58")).click(); //Select one time

		//next 15 day's date
		SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yy");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date()); // Using today's date
        String startdate = sdf.format(c.getTime());
        System.out.println(startdate);
        
        c.add(Calendar.DATE, 5); // Adding 5 days
        
        String enddate = sdf.format(c.getTime());
        System.out.println(enddate);
       
		driver.findElement(By.xpath("(//input[@class =\"form-control fs-14 fw-400 text-base-primary startDate date-width ng-pristine ng-untouched ng-valid ng-valid-maxlength ng-not-empty\"])[1]")).sendKeys(startdate); // Start date
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@class =\"form-control fs-14 fw-400 text-base-primary endDate date-width ng-pristine ng-untouched ng-valid ng-valid-maxlength ng-empty\"])[1]")).sendKeys(enddate); //End date
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"groupSchedulemodal\"]/div/div/div[3]/button[1]")).click();

		driver.findElement(By.xpath("//*[@class=\"btn btn-outline-header\"and text() ='Update']")).click();

		System.out.println("scheduled Group added successfully");
		Thread.sleep(3000);
	}
	
	@Test(dependsOnMethods ="groupScheduleRC")
	//@Test(enabled = false)
		public static void addQuestion() throws InterruptedException {

			driver.findElement(By.xpath("//button[@title=\"Add a new question\"]")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[text()=\"Select Question Or Add New Question\"]")).click();//Add question
			Thread.sleep(2000);

			driver.findElement(By.xpath("//h5 [text()=\" Med Coolatta Cream\"]")).click(); //Select Question
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span [text()=\"Select Input Type \"]")).click(); //Select Input type
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//h5 [@class=\"title fs-16 fw-500 text-base-primary mb-0 ng-binding\"and text()=\"Checkbox\"]")).click();//select Checkbox input type
			driver.findElement(By.xpath("//h5 [@class=\"title fs-16 fw-500 text-base-primary mb-0 ng-binding\"and text()=\"Temperature\"]")).click();//select temp input type
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//md-radio-button[@class=\"group-item\"])[1]")).click(); // select three reading(index 2 for middle reading)
			Thread.sleep(3000);
			//driver.findElement(By.xpath("//span[text()=\"Generate Corrective Action\"]")).click(); // disable CA
			driver.findElement(By.xpath("(//input[@class=\"form-control ng-pristine ng-untouched ng-empty ng-invalid ng-invalid-required\"])[1]")).sendKeys("79.50"); //Target value of CA
			driver.findElement(By.xpath("//*[@id=\"addEditQuestion\"]/div/div/div[2]/div[5]/div[2]/div[2]/input")).sendKeys("70"); // Min value of CA
			driver.findElement(By.xpath("//*[@id=\"addEditQuestion\"]/div/div/div[2]/div[5]/div[2]/div[3]/input")).sendKeys("80.12"); // Max value of CA
			Thread.sleep(2000);

			driver.findElement(By.xpath("//md-radio-button[@class=\"group-item d-flex\"]")).click(); //check select knowledge content option
			driver.findElement(By.xpath("//span[text()=\"Select Knowledge Content \"]")).click(); // select content list
			Thread.sleep(3000);
			driver.findElement(By.xpath("//span[text()=\"Adjustment Global Help Pages\"]")).click(); //Select content

			driver.findElement(By.xpath("//div[@class=\"selectionBox form-control text-truncate\"]/parent :: div[@class=\"col inputSelectItem w-100\"]")).click(); // select category option
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[text()=\"@Electronics maintenance\"]")).click(); //select category
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[text() =\"Coffee machine maintenance\"]")).click(); //select sub category
			driver.findElement(By.xpath("(//md-select[@class=\"fs-14 fw-400 text-base-primary ng-pristine ng-untouched ng-valid md-no-asterisk ng-empty\"])[1]")).click(); //select priority
			driver.findElement(By.xpath("//div[text()=\"Low\"]")).click();//select Low priority


			driver.findElement(By.xpath("//span[@class=\"text-base-primary fs-14 fw-400 ng-scope\" and text()=\"Allow Image Attachment\"]")).click();//Allow Attachment
			driver.findElement(By.xpath("//span[text() = \"Allow N/A\"]")).click();// Allow NA
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[text() = \"Question Schedule Adjustments\"]")).click();// Expand Question adjustment

			SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yy");
	        Calendar c = Calendar.getInstance();
	        c.setTime(new Date()); // Using today's date
	        String Qstartdate = sdf.format(c.getTime());
	        System.out.println("Question Schedule Start Date: "+Qstartdate);

	        c.add(Calendar.DATE, 15 ); // Adding 5 days

	        String Qenddate = sdf.format(c.getTime());
	        System.out.println("Question Schedule Start Date: "+Qenddate);

			driver.findElement(By.xpath("/html/body/div[1]/div/div/div[1]/div[5]/div[5]/div/div/div[2]/div[9]/div[2]/div[1]/div/div[1]/input")).sendKeys(Qstartdate); // Start date
			Thread.sleep(2000);

			driver.findElement(By.xpath("/html/body/div[1]/div/div/div[1]/div[5]/div[5]/div/div/div[2]/div[9]/div[2]/div[1]/div/div[2]/input")).sendKeys(Qenddate); //End date
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//span[text()=\"Only Include This Question On Selected Days Of The Week.\"])[1]")).click();//enable question schedule
			driver.findElement(By.xpath("//md-select[@class=\"fs-14 fw-400 text-base-primary ng-pristine ng-untouched ng-valid ng-empty ng-valid-md-multiple\"]")).click(); //select day drop down
			Thread.sleep(2000);
			driver.findElement(By.id("select_option_46")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//*[@class=\"svg-inline--fa fa-times fa-w-12 fa-3x cursor-pointer pull-right\"])[4]")).click();//close popup
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@class=\"btn fs-14 fw-500\" and text() =\"Add\"]")).click();//Add button
			Thread.sleep(2000);

			Thread.sleep(3000);
			driver.findElement(By.xpath("//span[text() = \"Book Task\"]")).click();

		}
	
	@Test(dependsOnMethods = "addQuestion")
	public static void addQuestion_validation() throws InterruptedException {
		String toastmessage = driver.findElement(By.xpath("//span[@class = 'md-toast-text ng-binding']")).getText();
		System.out.println(toastmessage);
	    Assert.assertEquals(toastmessage, "Question added successfully.");
	Thread.sleep(3000);
	}



	}

















