package extensions;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utilities.CommonOps;

public class UIActions extends CommonOps {

    @Step("Click on Elements")
    public static void click(WebElement elem) {
        //some wait and then click
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        elem.click();
    }
    @Step("Update Text Element")

    public static void updateText(WebElement elem, String text) {
        //some wait and then click
        wait.until(ExpectedConditions.visibilityOf(elem));
        elem.sendKeys(text);
    }
    @Step("Update DropDown Element")

    public static void updateDropDown(WebElement elem, String text) {
        //some wait and then click
        wait.until(ExpectedConditions.visibilityOf(elem));
        Select dropDown = new Select(elem);
        dropDown.selectByVisibleText(text);

    }
    @Step("Mouse Hover Element")

    public static void mouseHover(WebElement elem1, WebElement elem2) {
        //some wait and then click

        actions.moveToElement(elem1).moveToElement(elem2).click().build().perform();

    }
}
