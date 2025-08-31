package Step_definitions;

import Pages.login_page;
import Utility.Hooks;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.*;

import java.time.Duration;

public class login_Stepdefs {

    public AndroidDriver driver;

    login_page lp;

    public login_Stepdefs () throws Exception {

        this.driver = Hooks.Setup();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

        lp = new login_page(driver);
    }

    @Given("user open app")
    public void userOpenApp() throws Exception {

        lp.clickAP();
    }


    @And("user give phone number")
    public void userGivenPhoneNumber() throws Exception {
        lp.phnNum();
    }

    @And("user given password")
    public void userGivenPassword() throws Exception {

        lp.enterPassword();
    }
}
