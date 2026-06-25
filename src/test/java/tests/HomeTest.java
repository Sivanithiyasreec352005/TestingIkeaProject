package tests;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
public class HomeTest extends BaseTest {
    @Test
    public void searchTest() {
        HomePage home = new HomePage(driver);
        home.searchProduct("Laptop");
    }
}