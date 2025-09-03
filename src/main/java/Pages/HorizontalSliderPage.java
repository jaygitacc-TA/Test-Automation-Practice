package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HorizontalSliderPage {
    private WebDriver driver;
    private By currentValue = By.id("range");
    private By slider = By.tagName("input");
    public HorizontalSliderPage(WebDriver driver){
        this.driver=driver;
    }

    public String getSliderValue(){
        return driver.findElement(currentValue).getText();

    }
    public String setSliderValue(String targetValue){
        if(getSliderValue().equals(targetValue))
            return getSliderValue();
        else{
            driver.findElement(slider).sendKeys(Keys.ARROW_RIGHT);
            System.out.println(getSliderValue());
            return setSliderValue(targetValue);
        }

    }
}
