package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmailSentPage {
    WebDriver driver;
    private By errorMessage = By.tagName("h1");
    public EmailSentPage(WebDriver driver){
        this.driver=driver;
    }
    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }


}
