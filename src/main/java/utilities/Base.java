package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import pageObjects.grafana.AddNewUserPage;
import pageObjects.grafana.AdminMenuPage;
import pageObjects.grafana.EditUserPage;
import pageObjects.grafana.UsersAdminMenuPage;

public class Base {
    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static Actions actions;
    protected static SoftAssert softAssert;

    //Page Objects
    protected static pageObjects.grafana.LoginPage grafanaLogin;
    protected static pageObjects.grafana.MainPage grafanaMain;
    protected static pageObjects.grafana.LeftMenuPage grafanaLeftMenu;
  //  protected static pageObjects.grafana.AdminPage grafanaAdminPage;
    protected static AdminMenuPage grafanaAdminPage;
    protected static UsersAdminMenuPage grafanaUserAdminMenuPage;
    protected static AddNewUserPage grafanaAddNewUser;

    protected static EditUserPage grafanaEditUser;





}
