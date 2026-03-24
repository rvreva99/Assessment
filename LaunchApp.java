package Revathy.MyAssessment;

import org.testng.annotations.Test;
import Pages.LoginPg;
import Test.BaseClass;

public class LaunchApp extends BaseClass {

    @Test (priority = 0)
    public void loginTest() {

        LoginPg lp = new LoginPg(driver);

        lp.login();
        lp.setup("use@yopmail.com");
        lp.password("Work");
        lp.in();
    }
}