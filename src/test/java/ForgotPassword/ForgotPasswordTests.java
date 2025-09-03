package ForgotPassword;

import Pages.EmailSentPage;
import Pages.ForgotPasswordPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ForgotPasswordTests extends BaseTests {
    @Test
    public void testSuccessfullPassword(){
        ForgotPasswordPage forgotPasswordPage1 = homePage.clickForgotPassword();
        forgotPasswordPage1.setEmail("test@example.com");
        EmailSentPage emailSentPage = forgotPasswordPage1.clickRetrievePasswordButton();
        assertEquals(emailSentPage.getErrorMessage(), "Internal Server Error", "Incorrect value");
    }


}
