package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DesktopsSearchPage;
import pages.HomePage;
import pages.LoginPage;
import pages.TabletPage;

import java.io.IOException;


public class OpenTabletPageTest extends BasicTest{
    @Test(dataProvider="LoginData")
    public void testOpeningOfTabletPage(String email,String password) throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.navigateToLoginPage();
        LoginPage login=new LoginPage(driver);
        String pass = String.valueOf((int) Double.parseDouble(password));
        login.doLogin(email,pass);
        login.clickSubmit(driver);
        home.navigateToTabletPage();
        TabletPage tablets = new TabletPage(driver);
        Assert.assertTrue(tablets.assertTabletinBreadcrumb().contains("Tablets"));
        Assert.assertTrue(tablets.assertTabletinLeftMenu().contains("Tablets"));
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
