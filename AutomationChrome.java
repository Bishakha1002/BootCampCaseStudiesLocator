package FourthCaseStudy;
import java.util.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class AutomationChrome {
@Test
public void test() {
    WebDriver d = new ChromeDriver();
    d.get("http://automationpractice.com/index.php");

    System.out.println("Title: " + d.getTitle());
    System.out.println("Title Length: " + d.getTitle().length());

    System.out.println("URL: " + d.getCurrentUrl());

    String src = d.getPageSource();
    System.out.println("Source Length: " + src.length());

    List<WebElement> links = d.findElements(By.tagName("a"));
    System.out.println("Links: " + links.size());

    d.quit();
}

}



