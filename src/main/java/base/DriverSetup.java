package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverSetup {

    public static WebDriver getDriver(String browser) {
        WebDriver driver = null;

        try {
            if (browser.equalsIgnoreCase("chrome")) {

                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                System.out.println("Chrome browser launched");

            } else if (browser.equalsIgnoreCase("edge")) {

                System.setProperty("webdriver.edge.driver",
                        "C:\\Drivers\\msedgedriver.exe");
                driver = new EdgeDriver();
                System.out.println("Edge browser launched");

            } else {
                throw new RuntimeException("Unsupported browser");
            }

            driver.manage().window().maximize();
            driver.get("https://www.flipkart.com");
            System.out.println("🌐 Navigated to Flipkart");

        } catch (Exception e) {
            System.out.println("Error creating driver: " + e.getMessage());
        }

        return driver;
    }
}