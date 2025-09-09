package pageObjects.grafana;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class AdminMenuPage {


    @FindBy(how = How.XPATH,using ="//a[@href='/admin/general']")
    public WebElement link_general;

    @FindBy(how = How.XPATH,using ="//a[@href='/admin/plugins']")
    public WebElement link_plugins;
    @FindBy(how = How.XPATH,using ="//a[@href='/admin/access']")
    public WebElement link_access;
    @FindBy(how = How.XPATH,using ="//a[@href='/admin/users']")
    public WebElement link_users;
}
