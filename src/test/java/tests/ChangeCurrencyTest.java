package tests;

import Utils.ExcelUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DesktopsSearchPage;
import pages.HomePage;
import pages.LoginPage;

import java.io.IOException;


public class ChangeCurrencyTest extends BasicTest{
    @Test(dataProvider="LoginData")
    public void testChangeCurrency(String email,String password) throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.navigateToLoginPage();
        LoginPage login=new LoginPage(driver);
        String pass = String.valueOf((int) Double.parseDouble(password));
        login.doLogin(email,pass);
        login.clickSubmit(driver);
        home.showAllDesktops();
        DesktopsSearchPage allDesktops = new DesktopsSearchPage(driver);
        allDesktops.changeCurrencyToEuro();
        String changedCurrency = allDesktops.assertChangeOfCurr();
        Assert.assertTrue(changedCurrency.contains("€"));
        home.logout();
    }

    @DataProvider(name = "LoginData")
    public Object[][] getExcelData() throws IOException {
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx", "Sheet2");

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
