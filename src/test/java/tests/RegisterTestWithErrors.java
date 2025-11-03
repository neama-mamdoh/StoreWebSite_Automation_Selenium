package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class RegisterTestWithErrors extends BasicTest{
   HomePage home;
   RegisterPage register;
   String currentTime = String.valueOf(System.currentTimeMillis());
    @Test(dataProvider="SignUpData")
    public void testRegisterWithErrors(String firstname,String lastname) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToRegisterPage();
        register = new RegisterPage(driver);
        register.doSignup(firstname,lastname);
        //String registermsg=register.clickSubmit();
        Assert.assertEquals(register.returnErrOnMail(), "E-Mail Address does not appear to be valid!");
        Assert.assertEquals(register.returnErrOnphone(), "Telephone must be between 3 and 32 characters!");
        Assert.assertEquals(register.returnErrOnpass(), "Password must be between 4 and 20 characters!");
        Assert.assertTrue(register.returnErrOnprivacy().contains("Warning: You must agree to the Privacy Policy!"));
    }

    @DataProvider
    public Object [] [] SignUpData ()
    {
        Object [][] data = new Object [1][2];

        data [0][0] = "Neama";		data [0][1] = "Mamdoh";

        return data;
    }
}
