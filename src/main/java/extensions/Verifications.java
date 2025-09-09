package extensions;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utilities.CommonOps;
import java.util.List;
import static org.testng.Assert.assertEquals;

public class Verifications extends CommonOps {

    @Step("Verify Text In Element")
    public static void verifyTextInElement(WebElement elem, String expected){
        wait.until(ExpectedConditions.visibilityOf(elem));
        assertEquals(elem.getText(), expected);
    }
    @Step("Verify NUmber Of Elements")
    public static void numberOfElements(List<WebElement> elems, int expected){
        wait.until(ExpectedConditions.visibilityOf(elems.get(elems.size()-1)));
        assertEquals(elems.size(),expected);
    }
    @Step("Verify Visibility of Elements (Soft-Assertion")
    public static void visibiltyOfElements(List<WebElement> elems){
        for (WebElement elem: elems){
            softAssert.assertTrue(elem.isDisplayed(),"Sorry"+elem.getText()+"Not Displayed");
        }
        softAssert.assertAll("Some elements were not displayed");
        }
    }

