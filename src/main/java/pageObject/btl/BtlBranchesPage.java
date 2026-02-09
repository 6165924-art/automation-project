package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BtlBranchesPage extends BtlBasePage {

    public BtlBranchesPage(WebDriver driver) {
        super(driver);
    }
    public void oneBranch(){
        driver.findElement(By.className("SnifName")).click();
    }
}
