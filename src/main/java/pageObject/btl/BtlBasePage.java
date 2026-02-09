package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.btl.enums.Menu;

import java.awt.*;
import java.time.Duration;

public class BtlBasePage extends  BasePage{
    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public void navigate(Menu menuItem, String subMenu){
        WebElement menuItemElement= driver.findElement(By.id(menuItem.getMenuItem()));
        menuItemElement.click();

        WebElement link = driver.findElement(By.xpath(
                "//a[normalize-space()='"+subMenu+"']"
        ));
        link.click();
    }
    public void search(String message){
        driver.findElement(By.id("TopQuestions")).sendKeys(message);
        driver.findElement(By.id("ctl00_SiteHeader_reserve_btnSearch")).click();
    }

    public BtlBranchesPage branches(){ //סניפים
        driver.findElement(By.id("ctl00_Topmneu_BranchesHyperLink")).click();
    return new BtlBranchesPage(driver);
    }

    public BtlMoney openDmeyBituach(){
        navigate(Menu.MONEY,"דמי ביטוח לאומי");
        return new BtlMoney(driver);
    }

    public BtlAvtalaPage openAvtala(){
        navigate(Menu.KITSBAOT,"אבטלה");
        return new BtlAvtalaPage(driver);
    }
}
