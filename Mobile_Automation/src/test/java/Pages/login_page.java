package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login_page {

    public login_page(AndroidDriver driver){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath= "//android.widget.TextView[@content-desc=\"Ami Probashi\"]")
    public WebElement clickapp;

    @FindBy(xpath= "//android.widget.TextView[@text=\"Continue\"]")
    public WebElement clickcntn;

    @FindBy(xpath ="//android.widget.EditText")
    public WebElement phn;

    @FindBy(xpath ="//android.widget.EditText")
    public WebElement pass;

    public void  clickAP() throws  Exception{
        clickapp.click();
        try {
            if (clickcntn.isDisplayed()){
                clickcntn.click();
                Thread.sleep(2000);
            }
        }catch (Exception e){

        }
        Thread.sleep(3000);
    }

//    public void  clickContinuebtn() throws Exception{
//        clickcntn.click();
//        Thread.sleep(3000);
//    }

    public void phnNum() throws Exception{
//        phn.click();
//        Thread.sleep(2000);
        phn.sendKeys("01642542291");

        clickcntn.click();
        Thread.sleep(30000);

    }
    public void enterPassword() throws Exception {
//        pass.click();
//        Thread.sleep(2000);
        pass.sendKeys("Ra0@test");
        Thread.sleep(2000);

        clickcntn.click();
        Thread.sleep(2000);
    }

}
