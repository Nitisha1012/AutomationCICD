package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Cucumber", glue = "booktask.stepdefinitions" , monochrome=true, 
plugin = {"html:target/cucumber.html" ,"rerun:target/failedSecnarios.txt"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}
