package cucumber.Options;


import io.cucumber.testng.AbstractTestNGCucumberTests;


@io.cucumber.testng.CucumberOptions(features="src/test/java/features",glue= {"stepDefinitions"})

public class TestRunner extends AbstractTestNGCucumberTests{
	
	
	

}
