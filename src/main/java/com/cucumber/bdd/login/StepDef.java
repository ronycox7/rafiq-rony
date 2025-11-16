package com.cucumber.bdd.login;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	
	WebDriver driver; // Global
	
	@Given("Open any browser")
	public void open_any_browser() {
	   driver = new ChromeDriver();
	   driver.manage().window().maximize();
	  
			     
	}

	@Given("Go to application with link")
	public void go_to_application_with_link() {
	   
	driver.get("file:///C:/Users/Rafiq/Desktop/QA%20Smarttech%20Banking.html");	
	    
	}

	@When("Put valid user")
	public void put_valid_user() {
	  driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch44");
	    
	}

	@When("Put valid password")
	public void put_valid_password() {
	   
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student123@"); 
	}

	@When("Click login button")
	public void click_login_button() {
	   
		driver.findElement(By.xpath("//*[@value='Login']")).click();
	}

	@Then("Login should pass & logout button should there")
	public void login_should_pass_logout_button_should_there() {

		Boolean Status =driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
		System.out.println("log out Button there or not =" +Status);
	    
		
		driver.quit();
	
	}

	@When("Put invalid user")
	public void put_invalid_user() {
	   
		 driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Rafiq");
	}

	@When("Put invalid password")
	public void put_invalid_password() {
	   
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("Rafiq123@");   
	}

	@Then("Login should fail with no logout button should be there")
	public void login_should_fail_with_no_logout_button_should_be_there() {
		
		
			try {
				Boolean Status =driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
				System.out.println("log out Button there or not =" +Status);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				
			}
		
		
		driver.quit(); 
	    
	} 

	@When("Put empty user")
	public void put_empty_user() {
		 driver.findElement(By.xpath("//*[@id='username']")).sendKeys("");   
	    
	}

	@When("Put empty password")
	public void put_empty_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys(""); 
	    
	}

	
	
	
	
	
	

}
