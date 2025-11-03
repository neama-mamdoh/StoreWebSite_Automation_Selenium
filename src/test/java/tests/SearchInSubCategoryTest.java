package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SearchPage;

import java.io.IOException;


public class SearchInSubCategoryTest extends BasicTest{
   HomePage home;
   LoginPage loginpg;
    @Test(dataProvider="LoginAndSearchData")
    public void testSearchInSubCategory(String email,String password,String searchKey) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToLoginPage();
        loginpg = new LoginPage(driver);
        String pass = String.valueOf((int) Double.parseDouble(password));
        loginpg.doLogin(email,pass);
        loginpg.clickSubmit();
        SearchPage search =home.navigateToSearch(searchKey);
        search.searchCriteria("Components");
        search.clickSearch();
        Assert.assertFalse(search.isElementPresent());
        search.searchInSubCategory();
        search.clickSearch();
        String searchTxt = search.assertSearchResult();
        Assert.assertTrue(searchTxt.contains(searchKey));



    }

    @DataProvider(name = "LoginAndSearchData")
    public Object[][] getExcelData() throws IOException {
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx", "Sheet4");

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
