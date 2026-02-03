package pages;

import org.openqa.selenium.By;

public class PageLocators {

    // ================= HOME =================

    public static final By CLOSE_POPUP =
            By.xpath("//button[text()='✕']");

    public static final By SEARCH_BOX =
            By.xpath("//input[@name='q']");

    public static final By SEARCH_BUTTON =
            By.xpath("//button[@type='submit']");

    // ================= RESULT TEXT =================

    public static final By RESULT_TEXT =
            By.xpath("//span[contains(text(),'Showing')]");

    public static final By SEARCH_QUERY =
            By.xpath("//span[contains(text(),'Showing')]/span");

    // ================= SORT SECTION =================

    // Whole Sort container
    public static final By SORT_CONTAINER =
            By.xpath("//div[contains(@class,'s6YJlm')]");

    // ALL sort options 
    public static final By ALL_SORT_OPTIONS =
            By.xpath("//div[contains(@class,'s6YJlm')]//div[contains(@class,'WNv7PR')]");

    // Individual options
    public static final By SORT_RELEVANCE =
            By.xpath("//div[contains(@class,'WNv7PR') and text()='Relevance']");

    public static final By SORT_POPULARITY =
            By.xpath("//div[contains(@class,'WNv7PR') and text()='Popularity']");

    public static final By SORT_PRICE_LOW_HIGH =
            By.xpath("//div[contains(@class,'WNv7PR') and contains(text(),'Low to High')]");

    public static final By SORT_PRICE_HIGH_LOW =
            By.xpath("//div[contains(@class,'WNv7PR') and contains(text(),'High to Low')]");

    public static final By SORT_NEWEST_FIRST =
            By.xpath("//div[contains(@class,'WNv7PR') and text()='Newest First']");

    // SELECTED SORT OPTION 
    public static final By SELECTED_SORT =
            By.xpath("//div[contains(@class,'WNv7PR') and contains(@class,'dKen0')]");
}

