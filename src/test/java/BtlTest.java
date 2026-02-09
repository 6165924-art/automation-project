import com.aventstack.extentreports.ExtentTest;
import extensions.ExtentReportExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.btl.*;
import pageObject.btl.enums.Menu;
import report.ExtentTestManager;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(ExtentReportExtension.class)
public class BtlTest extends BtlBaseTest{
    @Test
    @DisplayName("Check Search Filed")
    public void SearchTest(){
        ExtentTest test = ExtentTestManager.getTest();
        BtlBasePage HomeBtl = new BtlBasePage(driver);
        test.info("הזנת טקסט בשדה החיפוש, וביצוע החיפוש");
        HomeBtl.search("חישוב סכום דמי לידה ליום");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        test.info("בדיקה שתוצאת החיפוש עלתה");
        boolean result = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("#results h2"),"תוצאות חיפוש עבור חישוב סכום דמי לידה ליום")
        );
        assertTrue(result,"תוצאת החיפוש לא מוצגת!");
    }

    @Test
    public void BranchesTest(){
        BtlBasePage HomeBtl = new BtlBasePage(driver);
        BtlBranchesPage branchesPage = HomeBtl.branches();
        assertTrue(driver.getTitle().contains("סניפים וערוצי שירות"), "דף סניפים וערוצי שירות לא עלה");

        branchesPage.oneBranch();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("label")));
        List<WebElement>labels = driver.findElements(By.tagName("label"));
        String[] labelsText={
                "כתובת",
                "קבלת קהל",
                "מענה טלפוני"};
        for (int i=1;i<4&&i<labels.size();i++){
            String actualText = labels.get(i).getText();
            assertEquals(labelsText[i-1],actualText,"המידע של "+labelsText[i-1]+" לא הוצג");
        }
//        assertTrue(driver.getTitle().contains("כתובת"), "לא הוצגה כתובת");
//        assertTrue(driver.);
    }

    @Test
    public void DmeyBituach(){
        BtlBasePage HomeBtl = new BtlBasePage(driver);
        BtlMoney DmeyBituach = HomeBtl.openDmeyBituach();
        assertTrue(driver.getTitle().contains("דמי ביטוח לאומי"), "עמוד דמי ביטוח לאומי לא מוצג");

        BtlCalculateDmeyBituachPage calculatePage = DmeyBituach.calculate();
        assertTrue(driver.getTitle().contains("חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד"), "מחשבון לחישוב דמי ביטוח לאומי לא מוצג");

        calculatePage.bachurYeshivaStepOne();
//        assertTrue(driver.getTitle().contains("חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד"), "מחשבון לחישוב דמי ביטוח לאומי לא מוצג");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement stepTwoHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'צעד שני')]")
                )
        );
//        WebElement result = driver.findElement(By.xpath("//*[@id='header' and contains(., 'צעד שני')]"));
        assertTrue(stepTwoHeader.isDisplayed(), "צעד שני לא מוצג");

        calculatePage.BachurYeshivaStepTow();
        WebElement finishHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'סיום')]")
                )
        );
        assertTrue(finishHeader.isDisplayed(), "סיום לא מוצג");

//        WebDriverWait sumOfMoney = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement sumOfMoney = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//strong[contains(normalize-space(), '171')]")
                )
        );

        assertTrue(sumOfMoney.isDisplayed(), "סך כל דמי ביטוח לחודש לא מוצג");
    }

    @Test
    public void DmeyAvtala(){
        BtlBasePage HomeBtl = new BtlBasePage(driver);
        BtlAvtalaPage DmeyAvtala = HomeBtl.openAvtala();
        assertTrue(driver.getTitle().contains("אבטלה"), "עמוד אבטלה לא מוצג");

        DmeyAvtala.calculate();
        BtlCalculateDmeyAvtalaPage calculatePage =  DmeyAvtala.calculateDmeyAvtala();
        assertTrue(driver.getTitle().contains("חישוב סכום דמי אבטלה"), "עמוד חישוב סכום דמי אבטלה לא מוצג");

        calculatePage.DmeyAvtalaStepOne();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement stepTwoHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'צעד שני')]")
                )
        );
        assertTrue(stepTwoHeader.isDisplayed(), "צעד שני לא מוצג");

        calculatePage.DmeyAvtalaStepTow();

        WebElement finishHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'סיום')]")
                )
        );
        assertTrue(finishHeader.isDisplayed(), "סיום לא מוצג");

        WebElement avgSalary = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'CalcResult') and contains(@class,'ResultText')]//label[contains(normalize-space(), 'שכר יומי ממוצע לצורך חישוב דמי אבטלה')]")
                )
        );
        WebElement dailyDmeyAvtala = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'CalcResult') and contains(@class,'ResultText')]//label[contains(normalize-space(), 'דמי אבטלה ליום')]")
                )
        );
        WebElement monthlyDmeyAvtala = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'CalcResult') and contains(@class,'ResultText')]//label[contains(normalize-space(), 'דמי אבטלה לחודש')]")
                )
        );

        assertTrue(avgSalary.isDisplayed(), "שכר יומי ממוצע לצורך חישוב דמי אבטלה לא מוצג");
        assertTrue(dailyDmeyAvtala.isDisplayed(), "דמי אבטלה ליום לא מוצג");
        assertTrue(monthlyDmeyAvtala.isDisplayed(), "דמי אבטלה לחודש לא מוצג");
    }

    @DisplayName("בדיקת פתיחת העמוד {0}")
    @ParameterizedTest(name = "בדיקת פתיחת העמוד {0}")
    @CsvSource({"ילד נכה,ילד נכה","קצבת ילדים,ילדים","סיעוד,סיעוד","נפגעי עבודה,נפגעי עבודה","וועדות רפואיות,ועדות רפואיות"})
    public void Kitsbaot(String subMenu,String breadcrumbs){
        ExtentTest test = ExtentTestManager.getTest();
        BtlBasePage HomePage = new BtlBasePage(driver);
        test.info("פתיחת קצבאות והטבות, ואחר כך פתיחת "+subMenu);
        HomePage.navigate(Menu.KITSBAOT,subMenu);
        String actualBreadcrumbs = driver.findElement(By.cssSelector(".active.breadcrumbs-item")).getText().trim();
        test.info("בדיקה ש ה breadcrumbs שמופיע תקין");
        Assertions.assertEquals(breadcrumbs,actualBreadcrumbs,"לא נפתח עמוד "+breadcrumbs);
    }
}
