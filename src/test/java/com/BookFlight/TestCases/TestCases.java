package com.BookFlight.TestCases;

import com.BookFlight.pom.HomePages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {
    WebDriver driver;

    @BeforeTest
    public void lunchChromeBrowser() {
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void searchFlightTickets() throws InterruptedException {
        HomePages homePages = new HomePages(driver);
        homePages.closePopup();
        homePages.clickRoundTripButton();
        homePages.enterSourceCity();
        homePages.enterDestinationCity();
        homePages.selectDepatureDate();
        homePages.selectReturnDate();
        homePages.clickSearchButton();


    }

    @AfterTest
    public void closePopup(){
        driver.close();
    }
}
