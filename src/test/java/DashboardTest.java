import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DashboardTest {
    private WebDriver driver;
    private String DASHBOARD_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    private String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private String USERNAME = "Admin";
    private String PASSWORD = "admin123";

    @BeforeTest
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

//        Login trước khi test dashboard
        driver.get(LOGIN_URL);
        Thread.sleep(10000);
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys(USERNAME);

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys(PASSWORD);

        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(10000);
    }

//    test 1: kiem tra logo trang dashboard có hiển thị hay không

    @Test()
    public void testLogoSidebar() throws  InterruptedException {
//        test case 1:
//        tìm element chứa logo
//        Lưu ý: nếu trong element không có infor như là id, name, class name
//        => tìm element cha liền kề element đang xét
        WebElement logo = driver.findElement(By.className("oxd-brand-banner"));
        Assert.assertTrue(logo.isDisplayed(), "Logo không hiển thị");

//        test case 2:
//        test từng menu trong sidebar
        String[] menuItems = {
                "Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance",
                "Dashboard", "Directory", "Maintenance", "Claim", "Buzz"
        };

        for(String menuName: menuItems) {
            WebElement menu = driver.findElement(By.xpath("//span[text()='" + menuName + "']"));
            Assert.assertTrue(menu.isDisplayed(), "Menu " + menuName + " khong hien thi");

        }
    }

    @Test()
    public void testHeaderDashboard() throws  InterruptedException {
//        //h6[text()='Dashboard']
        WebElement dashboardTitle = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        Assert.assertTrue(dashboardTitle.isDisplayed(), "Tieu de Daskboard khong hien thi");

        WebElement userDropdown = driver.findElement(By.className("oxd-userdropdown-tab"));
        Assert.assertTrue(userDropdown.isDisplayed(), "Dropdown khong hien thi");
    }

    @AfterTest
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}
