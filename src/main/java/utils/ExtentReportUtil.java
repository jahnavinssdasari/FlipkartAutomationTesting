package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.markuputils.MarkupHelper;
//import com.aventstack.extentreports.markuputils.ExtentColor;
 
public class ExtentReportUtil {

    private static ExtentReports extent;
    private static ExtentTest test;
    private static String reportPath;

    public static void initReport() {
    File dir = new File("extendReport");
    if (!dir.exists()) {
        dir.mkdir();
    }

    String timestamp =
            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

    reportPath =
            "extendReport/Flipkart_Report_" + timestamp + ".html";

    ExtentSparkReporter reporter =
            new ExtentSparkReporter(reportPath);

    reporter.config().setReportName("Flipkart Laptop Automation Report");
    reporter.config().setDocumentTitle("Automation Test Report");

    extent = new ExtentReports();
    extent.attachReporter(reporter);

    extent.setSystemInfo("Project", "Flipkart Laptop Automation");
    extent.setSystemInfo("Tester", "Jahnavi");
    extent.setSystemInfo("Environment", "QA");

    }

    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    public static void logInfo(String message) {
        test.info(message);
    }

    public static void logPass(String message) {
        test.pass(message);
    }

    public static void logFailWithScreenshot(String message, String path) {
        test.fail(message,
                MediaEntityBuilder.createScreenCaptureFromPath(path).build());
    }

    public static String getReportPath() {
        return reportPath;
    }

    public static void logResultTable(
        String browser,
        String searchQuery,
        String pageRange,
        String itemCount,
        int sortCount,
        boolean newestSelected
) {
 
    String[][] tableData = {
            {"Browser", browser.toUpperCase()},
            {"Search Query", searchQuery},
            {"Page Range", pageRange},
            {"Items Found", itemCount},
            {"Sort Options Found", String.valueOf(sortCount)},
            {"Newest First Selected", newestSelected ? "YES" : "NO"}
    };
 
    test.info(
            MarkupHelper.createTable(tableData)
    );
}

    public static void logInfoWithScreenshot(String message, String screenshotPath) {
    test.info(message,
            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
    }

    public static void flushReport() {
        extent.flush();
    }
}