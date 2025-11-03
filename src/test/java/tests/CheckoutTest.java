package tests;

import Utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;

import java.io.IOException;


public class CheckoutTest extends BasicTest{
   HomePage home;
   LoginPage loginpg;
   CartPage cart;
    String currentTime = String.valueOf(System.currentTimeMillis());
    @Test(dataProvider="RegisterData")
    public void testCheckout(String firstname,String lastname,String email,String telephone,String password) throws InterruptedException {
        home = new HomePage(driver);
        home.navigateToRegisterPage();
        RegisterPage register = new RegisterPage(driver);
        register.doSignup(firstname,lastname,email+currentTime+"@gmail.com",telephone,password);
        String registermsg=register.clickSubmit();
        home.logout();
        home.navigateToLoginPage();
        loginpg = new LoginPage(driver);
        //String pass = String.valueOf((int) Double.parseDouble(password));
        loginpg.doLogin(email+currentTime+"@gmail.com" ,password);
        loginpg.clickSubmit();
        home.navigateToMP3Page();
        MP3Page MP3 = new MP3Page(driver);
        MP3.addToCart();
        String msgOnAddToCart = home.validateAdditionToCart();
        Assert.assertEquals(msgOnAddToCart, "iPod Shuffle");
        home.navigateToCart();
        cart=new CartPage(driver);
        String itemInCart = cart.validateItemAdditionToCart();
        Assert.assertEquals(itemInCart, "iPod Shuffle");
        String price =cart.validatePriceOnCart();
        cart.checkout();
        CheckoutPage checkout=new CheckoutPage(driver);
        checkout.addPaymentAddress("Neama","Mamdoh","aswan11","Aswan","203040");
        checkout.selectCountry("Egypt");
        checkout.selectRegion("Aswan");
        checkout.ClickCTNOnShip();
        checkout.ClickCTNOnShipMethod();
        checkout.ClickCTNOnPayment();
        Assert.assertTrue(price.contains(checkout.priceOnCheckout()));
        Assert.assertTrue(checkout.checkTotal());
        checkout.confirmOrder();
        Assert.assertTrue(checkout.msgOnConfirmation().contains("Your order has been placed!"));
        Assert.assertTrue(checkout.priceOnCheckout().contains("0"));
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
