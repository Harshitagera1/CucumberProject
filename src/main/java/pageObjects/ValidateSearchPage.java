package pageObjects;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import base1.Base0;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class ValidateSearchPage extends Base0 {
	WebDriver driver;
  
	public ValidateSearchPage(WebDriver driver) {
		this.driver = driver;
	}

	
	By activeInput = By.xpath("//input[@placeholder='Search Destination, Stay, or Trip']");
	

	public void closePopupIfPresent() {
//		try {
//			List<WebElement> popup = driver.findElements(By.xpath("//div[@role='dialog']//button"));
//			if (popup.size() > 0) {
//				popup.get(0).cli6ck();
//				System.out.println("Popup closed");
//			} else {
//				System.out.println("Popup not present");
//			}
//		} catch (Exception e) {
//			System.out.println("Popup handling skipped");
//		}
	}

	public void enterCity(String City) throws InterruptedException {
	

    driver.findElement(By.xpath("//span[normalize-space()='Where to?']/ancestor::div[@type='button']")).click();
    WebElement inputBox= driver.findElement(By.xpath("//span[normalize-space()='Where to?']/ancestor::div[@aria-expanded='true']//input"));
    inputBox.sendKeys(City);
	
	
  Thread.sleep(2000);
  driver.findElement(By.id("search-item-0")).click();
  

	logger.info("City selected:"+City);
	}

	public void clickCheckIn() throws InterruptedException {
		closePopupIfPresent();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		By checkInLocator = By.xpath("//span[contains(text(),'Check-in')]");
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(checkInLocator));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
		
		js.executeScript("arguments[0].click();", element);
		
		logger.info("Scrolled and clicked ");
	}

	public void selectCheckInDate(String checkIn, String checkOut) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By checkInLocator = By.xpath(
				"//div[contains(@class,'react-datepicker__day') and not (contains(@class,'outside-month')) and text()='"
						+ checkIn + "']");
		By checkOutLocator = By.xpath(
				"//div[contains(@class,'react-datepicker__day') and not (contains(@class,'outside-month')) and text()='"
						+ checkOut + "']");
		wait.until(ExpectedConditions.elementToBeClickable(checkInLocator)).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(checkOutLocator)).click();
//		
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,300)");
//		
		
		
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'max-w-4xl')]")));
//		System.out.println("Hotels loaded after date selection");
	}

	public void clickSearchButton() throws Exception{
		logger.info("inside click search button method");
	WebElement searchBtn=	driver.findElement(By.xpath("//div[@role='button' and contains(@class,'bg-light-brand-zostel')and contains(@class,'cursor-pointer')]"));
	searchBtn.click();
	Thread.sleep(3000);
	
	
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
	}
	public boolean areHotelDisplayed() throws Exception{
		List<WebElement>hotels= driver.findElements(By.xpath("//div[contains(@class,'hotel')]"));
		return hotels.size()>0;
		

	}
public void captureFirstHotelScreenshot(Scenario scenario) throws Exception{
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement firstHotel = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'property')])[1]")));
	byte[]screenshot=firstHotel.getScreenshotAs(OutputType.BYTES);
	Allure.addAttachment("First hotel screenshot",new ByteArrayInputStream(screenshot));
	System.out.println("Screenshot attached");
}
	
		
}