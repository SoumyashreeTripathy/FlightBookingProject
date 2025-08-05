package com.BookFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;


public class HomePages {

    // Local variable
    WebDriver driver;

    //Constructor
    public HomePages(WebDriver driver) {
        this.driver = driver;
    }
    // Locators
    By close = By.xpath("//span[@data-cy='closeModal']");
    By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
    By sourceCity = By.id("fromCity");
    By sourceSearchBox = By.xpath("//input[@aria-controls ='react-autowhatever-1']");
    By destinationCity = By.id("toCity");
    By destinationSearchBox = By.xpath("//input[@aria-controls ='react-autowhatever-1']");
    By searchButton =  By.xpath("//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']");

    // Action Methos
    public void closePopup() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(close).click();
        Thread.sleep(2000);
    }

    public void clickRoundTripButton() throws InterruptedException {
        driver.findElement(roundTripButton).click();
        Thread.sleep(2000);
    }

    //Dynamically will pass the city in sourcecity through ID
    public void enterSourceCity() throws InterruptedException {
         driver.findElement(sourceCity).click();
         Thread.sleep(2000);
        String fromCity = "New Delhi";
         driver.findElement(sourceSearchBox).sendKeys(fromCity);
         Thread.sleep(2000);
         driver.findElement(By.xpath("//span[text()='"+fromCity+"']")).click();

    }

    public void enterDestinationCity () throws InterruptedException {
        driver.findElement(destinationCity).click();
        Thread.sleep(2000);
        String toCity = "Hyderabad";
        driver.findElement(destinationSearchBox).sendKeys(toCity);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='"+toCity+"']")).click();
        Thread.sleep(2000);
    }
    public void selectDepatureDate() throws InterruptedException {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("window.scrollBy(450,490)", "");
        driver.findElement(By.xpath("//div[@aria-label='Wed Aug 27 2025']")).click();
        Thread.sleep(2000);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6000));
//        WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Wed Aug 27 2025']")));
//        dateElement.click();

    }

    public void selectReturnDate() throws InterruptedException {
        driver.findElement(By.xpath("//div[@aria-label='Sat Aug 30 2025']")).click();
        Thread.sleep(2000);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6000));
//        WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Wed Aug 27 2025']")));
//        dateElement.click();

    }

    public void clickSearchButton() throws InterruptedException {
        driver.findElement(searchButton).click();
        Thread.sleep(2000);

    }
}



