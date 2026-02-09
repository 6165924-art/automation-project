package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BtlAvtalaPage extends BtlBasePage{
    public BtlAvtalaPage(WebDriver driver){
        super(driver);
    }
    public void calculate(){
        WebElement link = driver.findElement(
                By.xpath("//a[.//strong[contains(text(),'למחשבוני דמי אבטלה')]]")
        );
        link.click();
    }

    public BtlCalculateDmeyAvtalaPage calculateDmeyAvtala(){
        driver.findElement(By.xpath("//div[@id='ctl00_PlaceHolderMain_SiteNodesControl_ChildrensDiv']//a[contains(normalize-space(), 'חישוב דמי אבטלה')]"
        )).click();
        return new BtlCalculateDmeyAvtalaPage(driver);
    }
}
