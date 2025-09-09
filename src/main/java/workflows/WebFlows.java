package workflows;

import extensions.UIActions;
import io.qameta.allure.Step;
import utilities.CommonOps;


public class WebFlows extends CommonOps {
    @Step("Business Flow: Login ")
    public static void login(String user, String pass) {
        UIActions.updateText(grafanaLogin.txt_username, user);
        UIActions.updateText(grafanaLogin.txt_password, pass);
        UIActions.click(grafanaLogin.btn_login);
        //Uninterruptibles.sleepUninterruptibly(500, TimeUnit.MILLISECONDS);
        UIActions.click(grafanaLogin.btn_skip);


    }
    @Step("Create New User")
    public static void createNewUser(String name, String email, String userName, String password) {
        UIActions.click(grafanaUserAdminMenuPage.btn_newUser);
        UIActions.updateText(grafanaAddNewUser.txt_name, name);
        UIActions.updateText(grafanaAddNewUser.txt_email, email);
        UIActions.updateText(grafanaAddNewUser.txt_userName, userName);
        UIActions.updateText(grafanaAddNewUser.txt_password, password);
        UIActions.click(grafanaAddNewUser.btn_create);


    }
    @Step("Delete Last User")
    public static void deleteLastUser( ) {
        UIActions.click(grafanaUserAdminMenuPage.btn_editUser.get(grafanaUserAdminMenuPage.btn_editUser.size()-1));
        UIActions.click(grafanaEditUser.btn_deleteUser);
        UIActions.click(grafanaUserAdminMenuPage.btn_confirmDeleteUser);

    }
}