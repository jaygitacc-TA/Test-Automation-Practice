package Login;


import Pages.LoginPage;
import Pages.SecureAreaPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginTests extends BaseTests {
    @Test
    public void testSuccessfullLogin(){
        LoginPage loginPage = homePage.clickFormAuthLink();
        loginPage.setUsername("tomsmith");
        loginPage.setPassword("SuperSecretPassword!");
        SecureAreaPage secureAreaPage = loginPage.clickLoginButton();
        assertEquals(secureAreaPage.getAlertText(),"You logged into a secure area!\n" +
                "×", "Bad Alert Text");

    }
}
