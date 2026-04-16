package booktask.stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import BookTaskCreation.TaskCreation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDefinitionImpl extends TaskCreation {

	WebDriver driver;
	@Given("^Login on (.+) with valid (.+) and (.+) and Accessid (.+)$")
	public void Logged_in_username_and_password(String baseurl, String username, String password, String accessid) throws InterruptedException  {
	
		
		TaskCreation.setup(baseurl, username, password, accessid);
		Thread.sleep(3000);		
	}
	
	@When("On book admin page fill all the details of task.")
	public void book_admin() throws InterruptedException {
		TaskCreation.addTask();		
	}
	
	@Then("Task created successfully message is displayes on the screen.")
	public void Addtask_Message_display_on_taskScreen() throws InterruptedException {
		TaskCreation.addTask_validation();
	}
	
	@Then("Add task group with equipment.")
	public void Add_task_group_with_equipment() throws InterruptedException {
		TaskCreation.addGroup();
	}
	@Then("Task Updated successfully message is displayes on the screen.")
	public void TaskUpdate_Message_display_on_taskScreen() throws InterruptedException {
		TaskCreation.addGroup_validation();
	}
	@Then("Schedule a group.")
	public void Schedule_a_group() throws InterruptedException {
		TaskCreation.groupScheduleRC();
	}
	
	@When ("Add Question with schedule.")
	public void Add_Question_with_schedule() throws InterruptedException {
		TaskCreation.addQuestion();;
	}
	
	
	@Then ("Question added successfully message is displayes on the screen.")
	public void Question_added_Message_display_on_taskScreen() throws InterruptedException {
		TaskCreation.addQuestion_validation();
	}
	
	@Then ("Verify newly added task in the task list.")
	public void Verify_newly_added_task_in_the_task_list() throws InterruptedException {
		TaskCreation.Tasklist();
	}
	
	
	
}
