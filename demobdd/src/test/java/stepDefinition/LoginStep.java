package stepDefinition;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import driver.DriverManager;
import io.cucumber.java.en.*;
import utils.TestManager;

public class LoginStep {

    @Given("user launches application")
    public void login_user(){
        DriverManager.getDriver().get("https://www.saucedemo.com");
        DriverManager.getDriver().findElement(By.id("user-name")).sendKeys(TestManager.getData("username").toString());
        DriverManager.getDriver().findElement(By.id("password")).sendKeys(TestManager.getData("password").toString());
    }

    @When("click submit button")
    public void click_submit_btn(){
        System.out.println("Thread ID: " + Thread.currentThread().threadId());
        System.out.println("Current URL: " + DriverManager.getDriver().getCurrentUrl());
        DriverManager.getDriver().findElement(By.id("login-button")).click();
    }

    @Then("validate dashboard screen")
    public void Validate_Login(){
       List<WebElement> loginBtn = DriverManager.getDriver().findElements(By.id("login-button"));
       Assert.assertTrue(loginBtn.isEmpty());
    }

}
