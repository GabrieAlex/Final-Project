package sanity;

import com.google.common.util.concurrent.Uninterruptibles;
import extensions.UIActions;
import extensions.Verifications;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import utilities.CommonOps;
import workflows.WebFlows;

import java.net.SocketOption;
import java.sql.SQLOutput;
import java.util.concurrent.TimeUnit;

public class GrafanaWeb extends CommonOps {

    @Test(description ="Test01 - Verify Header" )
    @Description("This Test login anda Verifies the main header")
    public void test01_VerifyHeader() {
        WebFlows.login("admin", "admin");
        Verifications.verifyTextInElement(grafanaMain.head_Dashboard, "Welcome to Grafana");

    }

    @Test(description =  "Test02 - Verify Default User")
    @Description("This Test Verifies the default user")
    public void test02_VerifyDefaultUsers() {
        UIActions.click(grafanaLeftMenu.btn_menu);
        UIActions.click(grafanaLeftMenu.btn_admin);
        UIActions.click(grafanaAdminPage.link_access);
        UIActions.click(grafanaAdminPage.link_users);
        Verifications.numberOfElements(grafanaUserAdminMenuPage.rows, 1);

    }

    @Test(description = "Test03 - Verify New User Creation")
    @Description("This Test Verifies that new user has been added")
    public void test03_VerifyNewUserCreated() {
        UIActions.click(grafanaLeftMenu.btn_menu);
        // Uninterruptibles.sleepUninterruptibly(2,TimeUnit.SECONDS);
        UIActions.click(grafanaAdminPage.link_access);
        UIActions.click(grafanaAdminPage.link_users);
        WebFlows.createNewUser("Alex", "alex.gabe@gmail.com", "Alex", "Alex8022");
        UIActions.click(grafanaAdminPage.link_users);
        Verifications.numberOfElements(grafanaUserAdminMenuPage.rows, 2);


    }

    @Test(description = "Test04 - Verify User Deleted")
    @Description("This Test verifies the deletion of the user")
    public void test04_VerifyNewUserDeletion() {
        UIActions.click(grafanaLeftMenu.btn_menu);
        UIActions.click(grafanaAdminPage.link_access);
        UIActions.click(grafanaAdminPage.link_users);
        WebFlows.deleteLastUser();
        Verifications.numberOfElements(grafanaUserAdminMenuPage.rows, 1);

    }

    @Test(description = "Test05 - Verify Help Steps")
    @Description("This Test Verifies the default heps steps are displayed(using soft assertion)")
    public void test05_VerifyHelpSteps() {
        Verifications.visibiltyOfElements(grafanaMain.list_HelpSteps);

    }
}
