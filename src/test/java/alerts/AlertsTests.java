package alerts;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AlertsTests extends BaseTests {

    @Test
    public void testAcceptAlert(){
        var alertsPage = homePage.clickJsAlerts();
        alertsPage.triggerAlert();
        alertsPage.acceptAlert();
        assertEquals(alertsPage.getResult(), "You successfully clicked an alert", "Incorrect result message");
    }

    @Test
    public void dismissAlert(){
        var alertsPage = homePage.clickJsAlerts();
        alertsPage.triggerConfirm();
        String text = alertsPage.getAlertText();
        alertsPage.cancelAlert();
        assertEquals(text,"I am a JS Confirm", "Incorrect JS Confirm text");
    }

    @Test
    public void PromptAlert(){
        var alertsPage = homePage.clickJsAlerts();
        alertsPage.triggerPrompt();
        alertsPage.setInputText("Let's do it");
        alertsPage.acceptAlert();
        assertTrue(alertsPage.getResult().contains("Let's do it"));
    }
}
