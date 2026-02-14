package base1;
import org.openqa.selenium.*;
import java.util.*;
import java.io.*;
import java.time.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class Base0 {
public static WebDriver driver;
public static Logger logger= LogManager.getLogger(Base0.class);
public static WebDriverWait wait;
public String getUrl() throws Exception{
	Properties prop=new Properties();
	prop.load(new FileInputStream("src\\main\\java\\base1\\data1.properties"));
	return prop.getProperty("url");
}
public void setup() throws Exception {
	WebDriverManager.chromedriver().setup();
	System.out.println("driver init");
//	ChromeOptions options =new ChromeOptions();
//	options.addArguments("--disable-notifications");
//	driver=new ChromeDriver(options);
	
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--disable-notifications");
	// Keep Chrome open after test ends
	options.setExperimentalOption("detach", true);

	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver(options);
	
	driver.manage().window().maximize();
	wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	driver.get(getUrl());
	
	
}
public void teardown() {
//	driver.quit();
}
}

