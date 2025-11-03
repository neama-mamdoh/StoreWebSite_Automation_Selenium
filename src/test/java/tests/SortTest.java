package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.PhonesPage;
import pages.SearchPage;

import java.io.IOException;


public class SortTest extends BasicTest{
   HomePage home;
   LoginPage loginpg;
    @Test(dataProvider="LoginAndSearchData")
    public void testSearch(String email,String password,String searchKey) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToLoginPage();
        loginpg = new LoginPage(driver);
        String pass = String.valueOf((int) Double.parseDouble(password));
        loginpg.doLogin(email,pass);
        loginpg.clickSubmit();
        PhonesPage phone =home.navigateToPhonePage();
        boolean resultOfSortFtomAtoZ = phone.sortFromAtoZ();
        Assert.assertTrue(resultOfSortFtomAtoZ);
        boolean resultOfSortFtomtZtoA = phone.sortFromZtoA();
        Assert.assertTrue(resultOfSortFtomtZtoA);
    }

    @DataProvider(name = "LoginAndSearchData")
    public Object[][] getExcelData() throws IOException {
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx", "Sheet3");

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
