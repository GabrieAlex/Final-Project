package pageObjects.grafana;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;

public class LeftMenuPage {
        @FindBy(how = How.XPATH, using = "//div[@data-testid='data-testid Nav toolbar']//div//button[@id='mega-menu-toggle']")
        public WebElement btn_menu;

        @FindBy(how = How.XPATH, using = "/html/body/div[2]/div[1]/nav/div/div[1]/div[2]/ul/div[7]/button")
        public WebElement btn_admin;




    }


