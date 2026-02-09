package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BtlCalculateDmeyAvtalaPage extends BtlBasePage{
    public BtlCalculateDmeyAvtalaPage(WebDriver driver){
        super(driver);
    }

    public void DmeyAvtalaStepOne() {
        String myDate = "01/01/2026";
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_DynDatePicker_PiturimDate_Date")).sendKeys(myDate);
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_rdb_age_1")).click();
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StartNavigationTemplateContainerID_StartNextButton")).click();
    }

    public void DmeyAvtalaStepTow(){
        Integer mySalary = 10000;
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl02_Txt_Sallary")).sendKeys(mySalary.toString());
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl03_Txt_Sallary")).sendKeys(mySalary.toString());
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl04_Txt_Sallary")).sendKeys(mySalary.toString());
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl05_Txt_Sallary")).sendKeys(mySalary.toString());
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl06_Txt_Sallary")).sendKeys(mySalary.toString());
        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl07_Txt_Sallary")).sendKeys(mySalary.toString());

        driver.findElement(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepNavigationTemplateContainerID_StepNextButton")).click();

    }
}
