package org.example.AbstractComponents;

import org.example.pageobjects.CartPage;
import org.example.pageobjects.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {
    WebDriver driver;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[routerlink*='cart']")
    WebElement cartHeader;

    // Fix this later if your orders link is different
    @FindBy(css = "[routerlink*='myorders']")
    WebElement orderHeader;

    By spinner = By.cssSelector(".ngx-spinner-overlay");

    public void waitForElementToAppear(By findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public void waitForWebElementToAppear(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementToDisappear(By findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
    }

    public void waitForWebElementToBeClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public CartPage goToCartPage() {
        waitForElementToDisappear(spinner);
        waitForWebElementToBeClickable(cartHeader);

        cartHeader.click();

        System.out.println("Click on the Cart button");
        return new CartPage(driver);
    }

    public OrderPage goToOrdersPage() {
        waitForElementToDisappear(spinner);
        waitForWebElementToBeClickable(orderHeader);

        orderHeader.click();

        System.out.println("Click on the Order button");
        return new OrderPage(driver);
    }

    public void waitForStaleness(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.stalenessOf(element));
    }
}