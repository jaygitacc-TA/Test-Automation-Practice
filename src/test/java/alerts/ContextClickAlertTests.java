package alerts;

import Pages.ContextMenuPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ContextClickAlertTests extends BaseTests {
    @Test
    public void alertMessageTest(){
        ContextMenuPage contextMenuPage = homePage.clickcontextMenu();
        contextMenuPage.rightClickArea();
        assertEquals(contextMenuPage.getAlertText(),"You selected a context menu", "Incorrect Text in alert");
    }
}
