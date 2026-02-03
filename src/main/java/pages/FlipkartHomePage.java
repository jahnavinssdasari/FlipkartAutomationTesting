package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FlipkartHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public FlipkartHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= POPUP =================

    public void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(PageLocators.CLOSE_POPUP)).click();
            System.out.println("Login popup closed");
        } catch (Exception e) {
            System.out.println("Login popup not found or already closed");
        }
    }

    // ================= SEARCH =================

    public void searchLaptop(String searchText) {
        try {
            WebElement searchBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(PageLocators.SEARCH_BOX)
            );
            searchBox.clear();
            searchBox.sendKeys(searchText);

            driver.findElement(PageLocators.SEARCH_BUTTON).click();
            System.out.println("Searching for: " + searchText);

            // wait for result text
            wait.until(ExpectedConditions.visibilityOfElementLocated(PageLocators.RESULT_TEXT));

        } catch (Exception e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }

    // ================= RESULT TEXT =================

    public String getResultText() {
        try {
            WebElement resultElement = driver.findElement(PageLocators.RESULT_TEXT);
            return resultElement.getText();
        } catch (Exception e) {
            System.out.println(" Result text not found");
            return "";
        }
    }

    public String getPageRange() {
        try {
            String fullText = getResultText();
            fullText = fullText.replace("–", "-");
            System.out.println("Full result text: " + fullText);

            // Showing 1 – 24 of 2,369 results
            Pattern pattern = Pattern.compile("Showing\\s+([\\d\\s–-]+)\\s+of");
            Matcher matcher = pattern.matcher(fullText);

            if (matcher.find()) {
                return matcher.group(1).trim();
            }
            return "Not found";

        } catch (Exception e) {
            return "Not found";
        }
    }

    public String getNumberOfItems() {
        try {
            String fullText = getResultText();

            Pattern pattern = Pattern.compile("of\\s+([\\d,]+)\\s+results");
            Matcher matcher = pattern.matcher(fullText);

            if (matcher.find()) {
                return matcher.group(1).trim();
            }
            return "Not found";

        } catch (Exception e) {
            return "Not found";
        }
    }

    public String getSearchQueryText() {
        try {
            WebElement queryElement = driver.findElement(PageLocators.SEARCH_QUERY);
            return queryElement.getText();
        } catch (Exception e) {
            return "";
        }
    }

    // ================= SORT =================

    public int getSortOptionCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(PageLocators.SORT_CONTAINER));

            List<WebElement> sortOptions =
                    driver.findElements(PageLocators.ALL_SORT_OPTIONS);

            System.out.println("\n SORT OPTIONS FOUND: " + sortOptions.size());

            for (int i = 0; i < sortOptions.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + sortOptions.get(i).getText());
            }

            return sortOptions.size();

        } catch (Exception e) {
            System.out.println("Error counting sort options");
            return 0;
        }
    }

    public void selectNewestFirst() {
    try {
        System.out.println("\n Selecting 'Newest First'");

        WebElement newest =
                wait.until(ExpectedConditions.elementToBeClickable(PageLocators.SORT_NEWEST_FIRST));
        newest.click();

        // Wait until sorting is applied (URL update)
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("recency"),
                ExpectedConditions.urlContains("recency_desc")
        ));

        // Wait until "Newest First" tab is visually selected
        wait.until(ExpectedConditions.attributeContains(
                PageLocators.SORT_NEWEST_FIRST,
                "class",
                "dKen0"
        ));

        System.out.println("Newest First applied successfully");

    } catch (Exception e) {
        System.out.println("Error selecting Newest First: " + e.getMessage());
    }
}



public boolean isNewestSelected() {
    try {
        String currentUrl = driver.getCurrentUrl();

        // Flipkart uses recency_desc for Newest First
        boolean isSelected = currentUrl.contains("sort=recency_desc");

        System.out.println("Current URL: " + currentUrl);
        System.out.println(" Newest First applied via URL? " + isSelected);

        return isSelected;

    } catch (Exception e) {
        return false;
    }
}



    public String getSelectedSortOption() {
        try {
            return driver.findElement(PageLocators.SELECTED_SORT).getText();
        } catch (Exception e) {
            return "No sort option selected";
        }
    }

    // ================= VALIDATION =================

    public boolean validateSearchQuery(String expectedQuery) {
        try {
            String actualQuery = getSearchQueryText();
            boolean matches = actualQuery.equalsIgnoreCase(expectedQuery);

            System.out.println(" Expected Query: " + expectedQuery);
            System.out.println(" Actual Query: " + actualQuery);

            return matches;

        } catch (Exception e) {
            return false;
        }
    }
}

