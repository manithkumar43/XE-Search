
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }
    public void launchUrl(String url){
        driver.get(url);
    }

    public String getTitle(){
        return driver.getTitle();
    }

    public void selectSuggestionAndClick(WebDriver driver, WebElement searchBox, String searchKeyword, String suggestionToClick,String suggestionsXpath) {
        // Type in the search box
        searchBox.sendKeys(searchKeyword);
    
        // Wait for the suggestion dropdowns to appear
        WebDriverWait wait = new WebDriverWait(driver, 10);
        List<WebElement> suggestionDropdowns = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath(suggestionsXpath)
            )
        );
    
        // Iterate and click the matching suggestion
        for (WebElement suggestion : suggestionDropdowns) {
            String dropdownText = suggestion.getText();
            if (dropdownText.contains(suggestionToClick)) {
                suggestion.click();
                System.out.println("Clicked on: " + dropdownText);
                break;
            }
        }
    }
    
    public void verifyFounderText(WebDriver driver, String elementXpath, String expectedText) {
        // Explicit wait to ensure the element is visible
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(elementXpath))
        );
    
        // Get the actual text
        String actualText = element.getText();
    
        // Verify and print result
        if (actualText.contains(expectedText)) {
            System.out.println(expectedText + " is present ? PASS - " + actualText);
        } else {
            System.out.println(expectedText + " is present ? FAIL - " + actualText);
        }
    }
    

    
    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        launchUrl("https://www.wikipedia.org");
        String title = getTitle();
        System.out.println("title found :"+title);
        if (title.toLowerCase().contains("wikipedia")) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }

    public void testCase02(){
        launchUrl("https://www.wikipedia.org");
        WebElement header = driver.findElement(By.className("central-textlogo-wrapper"));
        
        String headerText =header.getText();
        if(headerText.contains("Wikipedia")){
            System.out.println("Contains Wikipidia in Header ? : PASS--> "+headerText);
        }else{
            System.out.println("Contains Wikipidia in Header ? : FAIL"+headerText);
        }
        WebElement termsOfUSe = driver.findElement(By.linkText("Terms of Use"));
        WebElement Privacy = driver.findElement(By.linkText("Privacy Policy"));
        if (termsOfUSe.getText().contains("Terms of Use") && Privacy.getText().contains("Privacy Policy")) {
            System.out.println("Contains Terms of Use and Privacy Policy in Footer ? : PASS "+termsOfUSe.getText()+","+Privacy.getText());
        } else {
            System.out.println("Contains Terms of Use and Privacy Policy in Footer ? : FAIL " +termsOfUSe.getText()+","+Privacy.getText());
        }


    }

    public void testCase03(){
        launchUrl("https://www.wikipedia.org");
        WebElement searchbox = driver.findElement(By.id("searchInput"));
        this.selectSuggestionAndClick(driver, searchbox, "apple", "Apple Inc", "//div[@id='typeahead-suggestions']/div/a");
/* 
        WebElement searchbox = driver.findElement(By.id("searchInput"));
        searchbox.sendKeys("Apple");

        List<WebElement> suggestionDropdowns = driver.findElements(By.xpath("//div[@id='typeahead-suggestions']/div/a"));
        for (WebElement suggestionDropdown : suggestionDropdowns) {
            String dropdownText = suggestionDropdown.getText();
            if(dropdownText.contains("Apple Inc")){
                suggestionDropdown.click();
                System.out.println("Clicked on :"+dropdownText);
                break;
            }
                 
        } */
        WebElement founder = driver.findElement(By.xpath("//th[text()='Founders']/following-sibling::td//a[text()='Steve Jobs']"));
        String founderName =founder.getText();
        if (founderName.contains("Steve Jobs")) {
            System.out.println("Steve jobs present as Founder ? PASS "+founderName);
        } else {
            System.out.println("Steve jobs present as Founder ? FAIL "+founderName);
        }
       


    }

    public void testCase04(){
        launchUrl("https://www.wikipedia.org");
        WebElement searchbox = driver.findElement(By.id("searchInput"));
        this.selectSuggestionAndClick(driver, searchbox, "microsoft", "Microsoft", "//div[@id='typeahead-suggestions']/div/a");

        this.verifyFounderText(driver, "//th[text()='Founders']/following-sibling::td//a[text()='Bill Gates']", "Bill Gates");

        WebElement ele = driver.findElement(By.xpath("//th[text()='Founders']/following-sibling::td//a[text()='Bill Gates']"));
        ele.click();
        String url =driver.getCurrentUrl();
        if (url.contains("Bill_Gates")) {
            System.out.println("Found Bill_Gates in Url PASS");
        } else {
            System.out.println("Not Found Bill_Gates in Url FAIL");
        }

        /* 
        WebElement founder = driver.findElement(By.xpath("//th[text()='Founders']/following-sibling::td//a[text()='Bill Gates']"));
        String founderName =founder.getText();
        if (founderName.contains("Bill Gates")) {
            founder.click();
            System.out.println("Clicked on Bill gates ? PASS "+founderName);
        } else {
            System.out.println("Clicked on Bill gates ? FAIL "+founderName);
        }
        */
    }
    public void testCase05(){
        launchUrl("https://www.wikipedia.org");
        WebElement mainPage = driver.findElement(By.id("js-link-box-en"));
        mainPage.click();
        WebElement menu = driver.findElement(By.xpath("//*[@id='vector-main-menu-dropdown-checkbox']"));
        menu.click();
        WebElement aboutLink = driver.findElement(By.xpath("//*[@id='n-aboutsite']/a/span"));
        aboutLink.click();
        String currenturl=driver.getCurrentUrl();
        if (currenturl.contains("About")) {
            System.out.println("About text available in link ? : PASS");
        } else {
            System.out.println("About text Not available in link ? : FAIL");
        }

    }
                 

}

