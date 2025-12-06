package tests;

import org.testng.annotations.Test;
import pages.CLContactListPage;
import pages.CLHomePage;
import utilities.ConfigReader;
import utilities.Driver;

public class C20_ReusableMethods {

    @Test
    void pageFactoryTest() {
        CLHomePage homePage = new CLHomePage();
        Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
        homePage.email.sendKeys("xyz");
        homePage.password.sendKeys(ConfigReader.getProperty("cl_password"));
        homePage.submit.click();
        System.out.println("Error: " + homePage.getErrorText());//This one does not use wait method.
        System.out.println("Error: " + homePage.getErrorTextBy());//This one uses wait method.
        Driver.closeDriver();
    }

}
