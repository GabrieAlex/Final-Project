package pageObjects.grafana;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class UsersAdminMenuPage {
    @FindBy(how = How.CSS, using = "tr[class='css-1e8ylo6-row']")
    public List<WebElement> rows;
    @FindBy(how = How.CSS, using = "a[class='css-td06pi-button']")
    public WebElement btn_newUser;

    @FindBy(how = How.XPATH, using = "//*[@id=\"pageContent\"]/div[3]/div/div[1]/div/div[2]/div[3]/div/table/tbody/tr[1]/td[9]/a")
    public List<WebElement> btn_editUser;

    @FindBy(how = How.XPATH, using = "/html/body/div[3]/div[2]/div[2]/div[2]/div/div[2]/button")
    public WebElement btn_confirmDeleteUser;




}
