package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class sign_page extends Base_page  {
    public sign_page(WebDriver driver)
    {
        super(driver);
    }
    private  By email =  By.id("email2");
    private  By password =  By.id("password");
    // private  By login =  By.xpath (//*[]);
    public void insert_mail(String mail) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys (mail);

    }


}
