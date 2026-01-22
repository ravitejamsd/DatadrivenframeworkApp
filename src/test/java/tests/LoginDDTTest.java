package tests;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.CSVUtils;
import org.testng.annotations.*;
import org.testng.Assert;

public class LoginDDTTest extends BaseTest {
//
//    @DataProvider(name = "excelData")
//    public Object[][] getExcelData() {
//        return ExcelUtils.getData("src/test/resources/testdata/loginData.xlsx", "Sheet1");
//    }

    @DataProvider(name = "csvData")
    public Object[][] getCSVData() {
        return CSVUtils.getData("src/test/resources/testdata/loginData.csv");
    }
//
//    @Test(dataProvider = "excelData")
//    public void loginExcelTest(String email, String pass, String expected) throws Exception {
//        setup();
//        LoginPage login = new LoginPage(driver);
//        login.login(email, pass);
//
//        if (expected.equals("PASS")) {
//            Assert.assertTrue(driver.getTitle().contains("Demo Web Shop"), "Login failed");
//        } else {
//            Assert.assertTrue(login.isErrorDisplayed(), "Error not shown for invalid");
//        }
//        teardown();
//    }
//}

    @Test(dataProvider = "csvData")
    public void loginCSVTest(String email, String pass, String expected) throws Exception {
        setup();
        LoginPage login = new LoginPage(driver);
        login.login(email, pass);

        if (expected.equals("PASS")) {
            Assert.assertTrue(driver.getTitle().contains("Demo Web Shop"), "Login failed");
        } else {
            Assert.assertTrue(login.isErrorDisplayed(), "Error not shown");
        }
        teardown();
    }
}
