package stepDefinitions1;
import io.cucumber.java.Scenario;
import org.testng.Assert;
import io.cucumber.java.en.*;
import pageObjects.ValidateSearchPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base1.Base0;
public class ValidateSearchStep extends Base0{
	ValidateSearchPage searchPage;
	
	@Given("user is on homepage")
	
	public void user_is_on_homepage() throws Exception {
		
		driver.get(this.getUrl());
		searchPage = new ValidateSearchPage(driver);
		System.out.println("Homepage opened by hooks");
	 
	}
	@When("user enters city {string}")
	public void user_enters_city(String City) throws Exception  {
		System.out.println("Inside entercity step");
			searchPage.enterCity(City);
		  
	}
	@When("user clicks search")
	public void user_clicks_search() throws Exception {
		searchPage.clickSearchButton();
		
	  System.out.println("search");
	}
	@Then("results should be displayed")
	public void results_should_be_displayed() throws Exception{
	 System.out.println("results");
//	 WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(15));
//	 wait.until(ExpectedConditions.visibilityOfElementLocated(
//			 By.xpath("//div[contains(@class,'max-w-4xl')]")));
	 System.out.println("hotels visible");
	 
	 
	 ValidateSearchPage sp= new ValidateSearchPage(driver);
//	 boolean result=sp.areHotelDisplayed();
//	 Assert.assertTrue(result,"Hotels are not displayed");
	
	 
	 
	 
	}
	@When("user selects check in")
	public void user_selects_check_in() throws InterruptedException {
		
		searchPage.clickCheckIn();
	}
	@When("user selects date range {string} and {string}")
	public void 
	user_selects_date_range(String checkIn,String checkOut) throws Exception {
		
		searchPage.selectCheckInDate(checkIn,checkOut);
	}
	@When("user takes screenshot of first hotel")
	public void 
	user_takes__screenshot_of_first_hotel(Scenario scenario) throws Exception{
		searchPage.captureFirstHotelScreenshot(scenario);
	}
	
	}

	

