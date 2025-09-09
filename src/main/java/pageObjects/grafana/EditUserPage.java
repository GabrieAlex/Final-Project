package pageObjects.grafana;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class EditUserPage {
    @FindBy(how = How.XPATH,using ="//*[@id=\"pageContent\"]/div[3]/div/div[1]/div/div[2]/div[1]/div[2]/button[1]/span")
    public WebElement btn_deleteUser;
}
