package page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Base_page {

    protected WebDriver driver;
    public Base_page(WebDriver driver)
    {

        this.driver = driver;



    }
}
