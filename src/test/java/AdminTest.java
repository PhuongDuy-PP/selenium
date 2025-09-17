import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdminTest {
    private WebDriver driver;
    private String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String USERNAME = "Admin";
    private String PASSWORD = "admin123";

    @BeforeTest()
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(LOGIN_URL);
        Thread.sleep(5000);

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(USERNAME);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(PASSWORD);

        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();

        Thread.sleep(5000);

//        chuyen sang trang admin
        WebElement menu = driver.findElement(By.xpath("//span[text()='Admin']"));
        menu.click();
        Thread.sleep(2000);
    }

    @Test()
    public void testAdminHeader() throws  InterruptedException {
        WebElement userBreadcumd = driver.findElement(By.xpath("//h6[text()='Admin']"));
        Assert.assertTrue(userBreadcumd.isDisplayed());

    }

    @Test()
    public void testSearchForm() throws  InterruptedException {
//        <div data-v-957b4417="" class="oxd-input-group__label-wrapper"><!---->
//            <label data-v-30ff22b1="" data-v-957b4417="" class="oxd-label">Username
//                        </label>
//        </div>
//        <div data-v-957b4417="" class="">
//            <input data-v-1f99f73c="" class="oxd-input oxd-input--active">
//        </div>

//        //label[text()='Username']/../following-sibling::div//input
//        following-sibling: tim thẻ kề với thẻ đang xét
        WebElement usernameInput = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input"));
//        Assert.assertTrue(usernameInput.isDisplayed());
        usernameInput.sendKeys("Admin");

//        click button Search
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        searchButton.click();
//        frontend se call API toi backend để render list data => cần có thời gian chờ
        Thread.sleep(3000);

//        kiem tra
//        B1: Tim the chua ket qua tra ve sau khi click button Search
//        B2: kiem tra co hien thi len browser
        WebElement searchResult = driver.findElement(By.xpath("//div[@class='oxd-table-card']//div[contains(text(), 'Admin')]"));
        Assert.assertTrue(searchResult.isDisplayed());
    }

    @AfterTest
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}
