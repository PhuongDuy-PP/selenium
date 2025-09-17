import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AirbnbTest {
    private WebDriver driver;
    private String HOME_URL = "https://demo4.cybersoft.edu.vn/";

    @BeforeTest
    public void setUp() throws  InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(HOME_URL);
        Thread.sleep(2000);
    }

    @Test()
    public void testHeader() throws InterruptedException {
        WebElement logoName = driver.findElement(By.xpath("//span[text()='airbnb']"));
        Assert.assertTrue(logoName.isDisplayed());

//        @class='menu-phone' => tìm thẻ mà có class='menu-phone' (tìm tuyệt đối)
//        Nếu thẻ đó có nhiều class => contains để tìm class bất kỳ
//        VD: //ul[contains(@class, 'menu-phone')]
        WebElement homeMenu = driver.findElement(By.xpath("//ul[contains(@class, 'menu-phone')]//a[text()='Home']"));
        Assert.assertTrue(homeMenu.isDisplayed());
        Assert.assertEquals(homeMenu.getText(), "Home");

        Thread.sleep(2000);
        WebElement avatarMenu = driver.findElement(By.xpath("//img[@src='https://cdn-icons-png.flaticon.com/512/6596/6596121.png']"));
        Assert.assertTrue(avatarMenu.isDisplayed());
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
