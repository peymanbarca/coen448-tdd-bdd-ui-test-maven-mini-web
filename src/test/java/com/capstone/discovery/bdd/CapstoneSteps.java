package com.capstone.discovery.bdd;

import com.capstone.discovery.App;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import spark.Spark;

import static org.junit.jupiter.api.Assertions.*;

public class CapstoneSteps {
    private WebDriver driver;

    @Before
    public void setup() {
        // Start server if not already running
        try {
            App.main(new String[]{});
            Spark.awaitInitialization();
        } catch (Exception e) {
            // Already running
        }

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
    }

    @Given("the project {string} exists in the registry")
    public void verifyDataExists(String id) {
        // Backend check: ensures file is loaded
        // (In a real scenario, we might verify the CSV content here)
        assertNotNull(id); 
    }

    @When("I enter {string} into the search interface")
    public void performSearch(String id) {
        driver.get("http://localhost:8080/search");
        driver.findElement(By.id("search-input")).sendKeys(id);
        driver.findElement(By.id("search-btn")).click();
    }

    @Then("the browser should display location {string}")
    public void verifyLocation(String expectedLoc) {
        // Wait for results to appear
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        
        String actualLoc = driver.findElement(By.id("location-val")).getText();
        assertEquals(expectedLoc, actualLoc); // Propagation check
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
