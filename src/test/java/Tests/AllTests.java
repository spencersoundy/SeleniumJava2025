package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

@Test
public class AllTests extends Base {

    //Login & Session
    @Test
    public void verifySuccessfulLogin() throws InterruptedException {
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("soundytest@gmail.com");
        loginPage.enterPasswordId("12345678");
        Thread.sleep(2000);
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
        Thread.sleep(2000);
        webAutomationAdvancePage.clickLogOutButton();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "verifySuccessfulLogin")
    public void verifyUnSuccessfulLogin() throws InterruptedException {
        loginPage.enterLoginEmail("soundytest@gmail.com");
        loginPage.enterPasswordId("123456789");
        Thread.sleep(2000);
        loginPage.clickLogin();
        Thread.sleep(4000);
        loginPage.acceptAlert();
        Thread.sleep(2000);

    }

    @Test(dependsOnMethods = "verifyUnSuccessfulLogin")
    public void verifySuccessfulLoginWithSpaces() throws InterruptedException {
        loginPage.enterLoginEmail(" soundytest@gmail.com ");
        loginPage.enterPasswordId("12345678");
        Thread.sleep(2000);
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
        Thread.sleep(2000);
        webAutomationAdvancePage.clickLogOutButton();
    }

    @Test(dependsOnMethods = "verifySuccessfulLoginWithSpaces")
    public void verifyForcedLogOut() throws InterruptedException {
        verifySuccessfulLogin();
        Thread.sleep(2000);
        homePage.clickHomeButton();
        homePage.clickLearningMaterial();
        Thread.sleep(2000);
        verifySuccessfulLogin();
        Thread.sleep(2000);
    }

//    @Test(dependsOnMethods = "verifyForcedLogOut")
//    public void verifyLogOut() throws InterruptedException {
//        webAutomationAdvancePage.clickLogOutButton();
//        Thread.sleep(4000);
//    }

    //Registration
//    @Test(dependsOnMethods = "verifyForcedLogOut")
//        public void passwordMismatchTest() throws InterruptedException {
//        registrationPage.clickSignUp();
//        registrationPage.enterFirstName("Nkosazana");
//        registrationPage.enterLastName("Nkosi");
//        registrationPage.enterRegisterEmail("nkosi@test.co.za");
//        registrationPage.enterRegisterPassword("12345678");
//        registrationPage.enterConfirmPassword("87654321");
//        Thread.sleep(2000);
//        registrationPage.clickRegisterSubmit();
//        Thread.sleep(2000);
//        registrationPage.acceptAlertR();
//        Thread.sleep(2000);
//        registrationPage.clickLogInToggle();
//
//    }
//
//    @Test(dependsOnMethods = "passwordMismatchTest")
//    public void invalidEmailTest() throws InterruptedException {
//        registrationPage.clickSignUp();
//        registrationPage.enterFirstName("Nkosazana");
//        registrationPage.enterLastName("Nkosi");
//        registrationPage.enterRegisterEmail("invalidemail");
//        registrationPage.enterRegisterPassword("12345678");
//        registrationPage.enterConfirmPassword("12345678");
//        Thread.sleep(2000);
//        registrationPage.clickRegisterSubmit();
//        Thread.sleep(2000);
//        registrationPage.acceptAlertR();
//        Thread.sleep(2000);
//    }
//
//    @Test(dependsOnMethods = "invalidEmailTest")
//    public void invalidPasswordLengthTest() throws InterruptedException {
//        //registrationPage.clickSignUp();
//        registrationPage.enterFirstName("Nkosazana");
//        registrationPage.enterLastName("Nkosi");
//        registrationPage.enterRegisterEmail("nkosi@test.co.za");
//        registrationPage.enterRegisterPassword("123");
//        registrationPage.enterConfirmPassword("123");
//        Thread.sleep(2000);
//        registrationPage.clickRegisterSubmit();
//        Thread.sleep(2000);
//        registrationPage.acceptAlertR();
//        Thread.sleep(2000);
//    }
//
//    @Test(dependsOnMethods = "invalidPasswordLengthTest")
//    public void successfulRegistrationTest() throws InterruptedException {
//        //registrationPage.clickSignUp();
//        registrationPage.enterFirstName("Nkosazana");
//        registrationPage.enterLastName("Nkosissssss");
//        registrationPage.enterRegisterEmail("nkosiqwesssssss@test.co.za");
//        registrationPage.enterRegisterPassword("12345678");
//        registrationPage.enterConfirmPassword("12345678");
//        Thread.sleep(2000);
//        registrationPage.clickRegisterSubmit();
//        Thread.sleep(2000);
//        registrationPage.acceptAlertR();
//        Thread.sleep(2000);
//    }

    //Step 1 validation
    @Test(dependsOnMethods = "verifyForcedLogOut")
    public void selectDeviceTypeTest() throws InterruptedException {
        loginPage.enterLoginEmail("soundytest@gmail.com");
        loginPage.enterPasswordId("12345678");
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
        learningMaterialPage.clickWebAutomationAdvanceTab();
        webAutomationAdvancePage.selectDeviceType("Phone");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "selectDeviceTypeTest")
    public void selectBrandTest() throws InterruptedException {
        webAutomationAdvancePage.selectBrand("Apple");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "selectBrandTest")
    public void selectStorageTest() throws InterruptedException {
        webAutomationAdvancePage.selectStorage("128GB");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "selectStorageTest")
        public void enterMoreThanOneQuantityTest() throws InterruptedException {
        webAutomationAdvancePage.enterQuantity("2");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "enterMoreThanOneQuantityTest")
    public void enterLessThanElevenQuantityTest() throws InterruptedException {
        webAutomationAdvancePage.enterQuantity("1");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "enterLessThanElevenQuantityTest")
    public void enterDeliveryAddressTest() throws InterruptedException {
        webAutomationAdvancePage.deliveryAddress("123 Main St, Cityville");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "enterDeliveryAddressTest")
    public void clickNextButtonTest() throws InterruptedException {
        webAutomationAdvancePage.clickNextButton();
        Thread.sleep(2000);
        webAutomationAdvancePage.clickInventoryBackButton();

    }

    //Panel Pricing
    @Test(dependsOnMethods = "clickNextButtonTest")
    public void addFirstDeviceTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectBrand("Apple");
        webAutomationAdvancePage.selectStorage("64gb");
        webAutomationAdvancePage.selectColor("blue");
        webAutomationAdvancePage.enterQuantity("1");
        webAutomationAdvancePage.deliveryAddress("456 Another St, Townsville");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "addFirstDeviceTest")
    public void secondDeviceTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeviceType("phone");
        webAutomationAdvancePage.selectBrand("samsung");
        webAutomationAdvancePage.selectStorage("128gb");
        webAutomationAdvancePage.selectColor("gold");
        webAutomationAdvancePage.enterQuantity("2");
        webAutomationAdvancePage.deliveryAddress("789 Different St, Villageville");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "secondDeviceTest")
    public void thirdDeviceTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeviceType("laptop");
        webAutomationAdvancePage.selectBrand("macbook air");
        webAutomationAdvancePage.selectStorage("256gb");
        webAutomationAdvancePage.selectColor("black");
        webAutomationAdvancePage.enterQuantity("1");
        webAutomationAdvancePage.deliveryAddress("1010 New St, Hamletville");
        webAutomationAdvancePage.clickNextButton();
        Thread.sleep(4000);
    }
    //Extras and Pricing
    @Test(dependsOnMethods = "thirdDeviceTest")
    public void shippingOptionTest() throws InterruptedException {
        webAutomationAdvancePage.selectShippingOptionExpress();
        Thread.sleep(2000);
        webAutomationAdvancePage.selectShippingOptionStandard();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "shippingOptionTest")
    public void warrantyOptionTest() throws InterruptedException {
        webAutomationAdvancePage.selectWarrantyOptionOneYear();
        Thread.sleep(2000);
        webAutomationAdvancePage.selectWarrantyOptionTwoYear();
        Thread.sleep(2000);
        webAutomationAdvancePage.selectWarrantyOptionNone();
        Thread.sleep(2000);
    }
    @Test(dependsOnMethods = "warrantyOptionTest")
    public void formulaCheckTest() throws InterruptedException {
        webAutomationAdvancePage.clickInventoryBackButton();
        webAutomationAdvancePage.selectDeviceType("phone");
        webAutomationAdvancePage.selectBrand("samsung");
        webAutomationAdvancePage.selectStorage("128gb");
        webAutomationAdvancePage.selectColor("gold");
        webAutomationAdvancePage.enterQuantity("2");
        webAutomationAdvancePage.deliveryAddress("789 Different St, Villageville");
        webAutomationAdvancePage.clickNextButton();
        webAutomationAdvancePage.selectShippingOptionExpress();
        webAutomationAdvancePage.selectWarrantyOptionOneYear();
        webAutomationAdvancePage.enterDiscountCode("SAVE10");
        webAutomationAdvancePage.clickApplyDiscountButton();
        Thread.sleep(4000);
    }

    //Discount codes





    @AfterTest
    public void closeBrowser(){
        driver.quit();
    }

}
