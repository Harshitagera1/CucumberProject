package hooks1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.cucumber.java.*;
import io.qameta.allure.Allure;
import base1.Base0;
import java.io.*;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
public class ScenarioHooks extends Base0{
@Before
public void startBrowser() throws Exception{
	logger.info("Browser is starting");
	if(driver ==null) {
		setup();
	}
	
	logger.info("Browser launched successfully");


	
}
@After
public void closeBrowser(Scenario scenario) throws IOException{
	logger.info("Test execution completed");
//	byte[]screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
//	Allure.addAttachment("Screenshot",new ByteArrayInputStream(screenshot));
      File src =
                ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src,  new File("screenshots/manali1.png"));
       
       driver.quit();
       logger.info("Browser closed");
    


	
//teardown();
}
}