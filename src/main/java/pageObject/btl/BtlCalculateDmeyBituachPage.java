package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BtlCalculateDmeyBituachPage extends BtlBasePage{
    public BtlCalculateDmeyBituachPage(WebDriver driver){
        super(driver);
    }

    public void bachurYeshivaStepOne(){
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_employeType_2")).click();
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_Gender_0")).click();

//        LocalDate today = LocalDate.now();
//        LocalDate maxDate = today.minusYears(18).minusDays(1);
//        LocalDate minDate = today.minusYears(70);
//        long daysBetween = ChronoUnit.DAYS.between(maxDate,maxDate);
//        long randomDays = ThreadLocalRandom.current().nextLong(daysBetween+1);
//        LocalDate date = minDate.plusDays(randomDays);

//        String dateForInput = date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

//        DateTimeFormatter for matter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        String dateForInput = date.format(formatter);
//
//        driver.findElement(By.id("dateInput")).sendKeys(dateForInput);

        String myDate = "26/06/2006";
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date")).sendKeys(myDate);
//        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date")).sendKeys(dateForInput);
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StartNavigationTemplateContainerID_StartNextButton")).click();
    }

    public void BachurYeshivaStepTow(){
        WebElement kitsbatNachut = driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_GetNechut_1"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", kitsbatNachut);

        kitsbatNachut.click();
        driver.findElement(By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StepNavigationTemplateContainerID_StepNextButton")).click();
    }
}