package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ContextMenuPage {
    private WebDriver driver;
    private By clickArea = By.id("hot-spot");

    public ContextMenuPage (WebDriver driver){
        this.driver = driver;
    }
    public void rightClickArea(){
        WebElement element = driver.findElement(clickArea);
        Actions actions = new Actions(driver);
        actions.contextClick(element);
    }

    public String getAlertText(){
        return driver.switchTo().alert().getText();
    }

}
