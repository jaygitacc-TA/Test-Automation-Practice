package alerts;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FileUploadTests extends BaseTests {
    @Test
    public void sucessfullFileUpload(){
        var fileUploadPage = homePage.clickFileUpload();
        fileUploadPage.uploadFile("C:\\Users\\jaybh\\OneDrive\\Desktop\\BLUR\\English.txt");
        fileUploadPage.clickUploadButton();
        assertEquals(fileUploadPage.getUploadedFileName(),"English.txt", "Incorrect File Name");

    }
}
