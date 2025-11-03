package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.io.IOException;


public class ValidLoginTest extends BasicTest{
   HomePage home;
   LoginPage loginpg;
    String currentTime = String.valueOf(System.currentTimeMillis());
    @Test(dataProvider="RegisterData")
    public void testValidLogin(String firstname,String lastname,String email,String telephone,String password) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToRegisterPage();
        RegisterPage register = new RegisterPage(driver);

        register.doSignup(firstname,lastname,email+currentTime+"@gmail.com",telephone,password);
        String registermsg=register.clickSubmit();
        home.logout();
        home.navigateToLoginPage();
        loginpg = new LoginPage(driver);
        String pass = String.valueOf((int) Double.parseDouble(password));
        loginpg.doLogin(email+currentTime+"@gmail.com" ,password);
        loginpg.clickSubmit();
        String loginmsg=loginpg.assertValidLogin();
        System.out.println(pass);
        Assert.assertEquals(loginmsg, "My Account");
    }

    @DataProvider(name = "RegisterData")
    public Object[][] getExcelData() throws IOException {
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx", "Sheet5");

        int rowCount = ExcelUtils.getRowCount();
        int colCount = ExcelUtils.getColumnCount();

        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = ExcelUtils.getCellData(i, j);
            }
        }
        return data;
    }

}
