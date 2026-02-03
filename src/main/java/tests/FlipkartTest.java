package tests;

import java.io.File;

import org.openqa.selenium.WebDriver;
import base.DriverSetup;
import pages.FlipkartHomePage;
import utils.ScreenshotUtil;
import utils.ExcelUtil;
import utils.ExtentReportUtil;
import java.awt.Desktop;


public class FlipkartTest {
    
    public static void main(String[] args) {
        
        System.out.println("\n ===== FLIPKART LAPTOP AUTOMATION TEST =====\n");
        ExtentReportUtil.initReport();
 
        runTestInBrowser("chrome");
        runTestInBrowser("edge");
 
        ExtentReportUtil.flushReport();
 
    //  OPEN REPORT AUTOMATICALLY
        try {
            File reportFile = new File(ExtentReportUtil.getReportPath());
            Desktop.getDesktop().browse(reportFile.toURI());
        } catch (Exception e) {
            System.out.println(" Unable to open HTML report automatically");
        }
        
        System.out.println("\n ===== ALL TESTS COMPLETED =====\n");
    }
    
    
    private static void runTestInBrowser(String browserName) {
        ExtentReportUtil.createTest("Flipkart Laptop Search - " + browserName);
        ExtentReportUtil.logInfo("Browser launched: " + browserName);
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTING IN " + browserName.toUpperCase() + " BROWSER");
        System.out.println("=".repeat(60) + "\n");
        
        WebDriver driver = null;
        
        try {
            // 1. LAUNCH BROWSER & OPEN FLIPKART
            driver = DriverSetup.getDriver(browserName);
            FlipkartHomePage home = new FlipkartHomePage(driver);
           
            // 2. CLOSE LOGIN POPUP
            ExtentReportUtil.logInfo("Closing login popup");
            home.closeLoginPopup();
            String homeShot = ScreenshotUtil.capture(driver, browserName + "_HomePage");
            //driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(2));
            
            
            // 3. SEARCH FOR LAPTOPS
            //String searchQuery = "laptops under 80000";
            ExtentReportUtil.logInfo("Searching for laptops");
            System.out.println(" STEP 1: Reading search query from Excel...");

            ExcelUtil.loadExcel(
                "src/test/resources/testdata/SearchData.xlsx",
                "SearchData"
            );

            String searchQuery = ExcelUtil.getSearchText(1, 0);

            System.out.println("   Search Query: " + searchQuery);

            home.searchLaptop(searchQuery);
           // String homeShot =  ScreenshotUtil.capture(driver, browserName + "_HomePage");
            ExtentReportUtil.logInfoWithScreenshot("Flipkart Home Page loaded", homeShot);
            ExtentReportUtil.logInfo("Search completed successfully");
            //Thread.sleep(3000);
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
            String searchShot = ScreenshotUtil.capture(driver, browserName + "_SearchResults");
 
            ExtentReportUtil.logInfoWithScreenshot("Search results displayed for query: " + searchQuery,searchShot);
            ScreenshotUtil.capture(driver, browserName + "_SearchResults");

            ExcelUtil.closeExcel();
            
            // 4. GET & DISPLAY SEARCH RESULTS
            System.out.println("\n STEP 2: Extracting search results...");
            String resultText = home.getResultText();
            System.out.println("   Complete text: " + resultText);
            
            // 5. VALIDATE SEARCH QUERY
            System.out.println("\n STEP 3: Validating search query...");
            boolean isSearchValid = home.validateSearchQuery(searchQuery);
            
            // 6. EXTRACT PAGE RANGE AND ITEM COUNT
            System.out.println("\n STEP 4: Extracting details...");
            String pageRange = home.getPageRange();
            String itemCount = home.getNumberOfItems();
            
            System.out.println("   Page Range: " + pageRange);
            System.out.println("   Items Found: " + itemCount);
            System.out.println("   Search Valid: " + (isSearchValid ? " YES" : " NO"));
            
            // 7. COUNT SORT OPTIONS
            System.out.println("\n STEP 5: Counting sort options...");
            int sortCount = home.getSortOptionCount();
            
            if (sortCount >= 4) {
                System.out.println("PASS: Found " + sortCount + " sort options (minimum 4 required)");
            } else {
                System.out.println("FAIL: Only found " + sortCount + " sort options (expected 4+)");
            }
            
            // 8. SELECT NEWEST FIRST
            System.out.println("\n STEP 6: Selecting 'Newest First'...");
            
            // Select Newest First
            home.selectNewestFirst();
            //ExtentReportUtil.logInfo("Selected 'Newest First' sort option");
            ScreenshotUtil.capture(driver, browserName + "_NewestFirst");
            
            // 9. VERIFY NEWEST FIRST IS SELECTED
            System.out.println("\n STEP 7: Verifying selection...");
            boolean isNewestSelected = home.isNewestSelected();
            ExtentReportUtil.logInfo("'Newest First' selection verified");
            String newestShot =ScreenshotUtil.capture(driver, browserName + "_NewestFirst");
            
            if (isNewestSelected) {
                ExtentReportUtil.logPass("Newest First sorting applied successfully");
                ExtentReportUtil.logInfoWithScreenshot("Newest First sorting result",newestShot);
                System.out.println("PASS: Newest First is properly selected");
            } else {
                ExtentReportUtil.logFailWithScreenshot("Newest First sorting NOT applied",newestShot);
                System.out.println("FAIL: Newest First is not selected");
            }

            ExtentReportUtil.logResultTable(
            browserName,
            searchQuery,
            pageRange,
            itemCount,
            sortCount,
            isNewestSelected
            );
            
            // 10. FINAL TEST SUMMARY
            System.out.println("\n" + "=".repeat(60));
            System.out.println(browserName.toUpperCase() + " TEST SUMMARY");
            System.out.println("=".repeat(60));
            System.out.println("   Browser: " + browserName);
            System.out.println("   Page Range: " + pageRange);
            System.out.println("   Items Found: " + itemCount);
            System.out.println("   Search Validation: " + (isSearchValid ? "PASS" : "FAIL"));
            System.out.println("   Sort Options Found: " + sortCount);
            System.out.println("   Newest First Selected: " + (isNewestSelected ? "YES" : "NO"));
            System.out.println("=".repeat(60));
            
            System.out.println("\n" + browserName.toUpperCase() + " TEST COMPLETED SUCCESSFULLY Yayy!\n");
            
        } catch (Exception e) {
            System.out.println("\n TEST FAILED IN " + browserName.toUpperCase() +
            ": " + e.getMessage());

    if (driver != null) {
        String screenshotPath = ScreenshotUtil.capture(driver, browserName + "_ERROR");

        ExtentReportUtil.logFailWithScreenshot("Test failed due to exception: " + e.getMessage(),screenshotPath);
    }

    e.printStackTrace();
            
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println( browserName.toUpperCase() + " browser closed\n");
            }
        }
    }
}