package pageObjects.grafana;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MainPage {
    @FindBy(how = How.XPATH,using ="//*[@id=\":r9:\"]/div/h1")
    public WebElement head_Dashboard;

    @FindBy(how = How.XPATH,using ="//div[@class='css-1vjouat']/a")
    public List<WebElement> list_HelpSteps;


}
