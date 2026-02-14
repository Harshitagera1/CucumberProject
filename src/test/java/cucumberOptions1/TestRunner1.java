package cucumberOptions1;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features="src//test//resources//features",
		glue= {"stepDefinitions1","hooks1"},
		plugin= {"pretty",
				"html:target/cucumber-report.html",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
		},
		monochrome= true)


		
public class TestRunner1 extends AbstractTestNGCucumberTests {

}