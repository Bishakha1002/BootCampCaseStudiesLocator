package ThirdCaseStudy;
import java.util.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

public class FireFox {
	@Test
	public void test() {
	    WebDriver d = new FirefoxDriver();
	    d.get("https://www.easycalculation.com/");

	    List<WebElement> links = d.findElements(By.tagName("a"));
	    System.out.println("Links: " + links.size());

	    for (WebElement e : links) {
	        System.out.println(e.getText());
	    }

	    d.quit();
	}
}