package org.example.pageobjects;

import org.example.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage extends AbstractComponent {
    WebDriver driver;
    WebDriverWait wait;
    public LandingPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id="userPassword")
    WebElement userPassword;
    @FindBy(id="login")
    WebElement submit;

    public ProductCatalogue loginApplication(String email,String password){
        userEmail.sendKeys(email);
        System.out.println("Enter the user email id :"+userEmail.getAttribute("value"));
        userPassword.sendKeys(password);
        System.out.println("Enter the password as :"+userPassword.getAttribute("value"));
        submit.click();
        System.out.println("Click on the submit button");
        ProductCatalogue productCatalogue=new ProductCatalogue(driver);
        return productCatalogue;
    }
    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client");
    }

}
