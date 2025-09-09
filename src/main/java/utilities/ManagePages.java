package utilities;

import org.openqa.selenium.support.PageFactory;
import pageObjects.grafana.AddNewUserPage;
import pageObjects.grafana.AdminMenuPage;
import pageObjects.grafana.EditUserPage;
import pageObjects.grafana.UsersAdminMenuPage;

public class ManagePages extends Base{

    public static void initGrafana(){
        grafanaLogin = PageFactory.initElements(driver, pageObjects.grafana.LoginPage.class);
        grafanaMain = PageFactory.initElements(driver, pageObjects.grafana.MainPage.class);
        grafanaLeftMenu = PageFactory.initElements(driver, pageObjects.grafana.LeftMenuPage.class);
        grafanaAdminPage = PageFactory.initElements(driver, AdminMenuPage.class);
        grafanaUserAdminMenuPage = PageFactory.initElements(driver, UsersAdminMenuPage.class);
        grafanaAddNewUser = PageFactory.initElements(driver, AddNewUserPage.class);
        grafanaEditUser = PageFactory.initElements(driver, EditUserPage.class);



    }

}
