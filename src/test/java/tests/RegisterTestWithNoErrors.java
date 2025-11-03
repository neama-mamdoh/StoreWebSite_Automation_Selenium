package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

import java.io.IOException;
import java.time.LocalDateTime;

public class RegisterTestWithNoErrors extends BasicTest{
   HomePage home;
   RegisterPage register;
   String currentTime = String.valueOf(System.currentTimeMillis());
    @Test(dataProvider="RegisterData")
    public void testRegister(String firstname,String lastname,String email,String telephone,String password) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToRegisterPage();
        register = new RegisterPage(driver);

        register.doSignup(firstname,lastname,email+currentTime+"@gmail.com",telephone,password);
        String registermsg=register.clickSubmit();
        Assert.assertEquals(registermsg, "Congratulations! Your new account has been successfully created!");
        home.logout();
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
