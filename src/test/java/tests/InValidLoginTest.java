package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.io.IOException;


public class InValidLoginTest extends BasicTest{
   HomePage home;
   LoginPage loginpg;
    @Test(dataProvider="LoginData")
    public void testInValidLogin(String email,String password) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToLoginPage();
        loginpg = new LoginPage(driver);

        loginpg.doLogin(email,password);
        loginpg.clickSubmit();
        System.out.println(loginpg.assertInValidLogin());
        Assert.assertTrue(loginpg.assertInValidLogin().contains("Warning: No match for E-Mail Address and/or Password."));
    }

    @DataProvider(name = "LoginData")
    public Object[][] getExcelData() throws IOException {
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx", "Sheet1");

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
