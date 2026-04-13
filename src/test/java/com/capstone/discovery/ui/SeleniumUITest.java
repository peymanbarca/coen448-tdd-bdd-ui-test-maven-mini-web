package com.capstone.discovery.ui;

import com.capstone.discovery.App;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import spark.Spark;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SeleniumUITest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    void setupClass() {
        // Start the Spark server once
        try {
            App.main(new String[]{});
        } catch (Exception e) {}

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @AfterAll
    void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
        // Don't stop Spark here to avoid issues with subsequent test suites in the same JVM
    }

    @Test
    void testPageTitle() {
        driver.get("http://localhost:8080");
        assertEquals("Capstone Discovery | Explore Research Metadata", driver.getTitle());
    }

    @Test
    void testSearchFunctionality() throws InterruptedException {
        driver.get("http://localhost:8080");

        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("search-input")));
        searchInput.sendKeys("Traffic");

        // Wait for results to filter
        wait.until(d -> d.findElements(By.className("project-card")).size() > 0);

        List<WebElement> results = driver.findElements(By.className("project-card"));
        assertTrue(results.size() >= 1);
        
        WebElement firstResultTitle = results.get(0).findElement(By.className("project-title"));
        assertTrue(firstResultTitle.getText().contains("Traffic"));
        Thread.sleep(3000);

    }


    @Test
    void testNoResults() {
        driver.get("http://localhost:8080");

        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("search-input")));
        searchInput.clear();
        searchInput.sendKeys("NonExistentProjectName123");

        WebElement emptyState = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("empty-state")));
        assertTrue(emptyState.isDisplayed());
        assertTrue(emptyState.getText().contains("No research metadata found"));
    }
}
