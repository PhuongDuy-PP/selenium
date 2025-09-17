import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {
    private WebDriver driver;
    private String LOGIN_PAGE_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String USERNAME = "Admin";
    private String PASSWORD = "admin123";

    @BeforeTest
    public void setUp() {
//        khoi tao ChromeDrive
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
//        setup browser toan man hinh
        driver.manage().window().maximize();
    }

//    test case for login successfull
//    priority giúp cho test case chạy theo thứ tự mong muốn
    @Test(priority = 1)
    public void testLoginSuccess() throws InterruptedException {
//        B1. Mở trang web
        driver.get(LOGIN_PAGE_URL);
        Thread.sleep(3000); // đợi load trang web

//        B2. Nhập username
//        các thẻ như input, button, p, div,... => selenium xem là WebElement
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(USERNAME);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(PASSWORD);

//       click nút login
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(3000);

//        kiem tra da vao duoc trang Dashboard chua
        String currentUrl = driver.getCurrentUrl();
        Assert.assertNotEquals(currentUrl, LOGIN_PAGE_URL);
//        Assert.assertTrue(currentUrl.contains("/dashboard"), "Login fail");
    }

    @Test(priority = 2)
    public void testLoginFail() throws  InterruptedException {
        //        B1. Mở trang web
        driver.get(LOGIN_PAGE_URL);
        Thread.sleep(3000); // đợi load trang web

//        B2. Nhập username
//        các thẻ như input, button, p, div,... => selenium xem là WebElement
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("wronguser");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("wronguser");

//       click nút login
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(3000);

//        kiem tra da vao duoc trang Dashboard chua
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, LOGIN_PAGE_URL);

    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
