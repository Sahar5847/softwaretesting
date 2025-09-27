package testcase;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.Base_page;
import page.sign_page;

import java.time.Duration;

public class sign_test_cases extends base_test  {
    sign_page sgn;
    Base_page Bp;
    base_test Bt;

    @Test
    public void valid_sign() throws InterruptedException {
        sgn = new sign_page(base_test_driver);
        Bp = new Base_page(base_test_driver);
       // Thread.sleep(10000);
//		base_test_driver.manage().timeouts().implicitlyWait (1);
        base_test_driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        sgn.insert_mail("eng.saharfawzy90@gmail.com");


       // sign_page sgn=new sign_page(base_test_driver);
      //  sgn.insert_mail("ooooooo");
      // String url = base_test_driver.getCurrentUrl();
      //  Assert.assertEquals("kkkk",url);

    }
}
