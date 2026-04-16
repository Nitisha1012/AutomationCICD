package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="@target/failedSecnarios.txt", glue = "booktask.stepdefinitions" , monochrome=true, 
plugin = {"html:target/cucumber.html" ,"rerun:target/failedSecnarios.txt"})
public class FailedtestRunner2 extends AbstractTestNGCucumberTests{

}
