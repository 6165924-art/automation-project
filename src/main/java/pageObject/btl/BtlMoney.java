package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BtlMoney extends BtlBasePage{
    public BtlMoney(WebDriver driver){
        super(driver);
    }

    public BtlCalculateDmeyBituachPage calculate(){
        WebElement link = driver.findElement(
                By.xpath("//a[.//strong[contains(text(),'מחשבון לחישוב דמי הביטוח')]]")
        );
        link.click();
        return new BtlCalculateDmeyBituachPage(driver);
    }
}
