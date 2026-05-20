package project;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DropdownMenu {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        // Initializes ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void registrationTest() throws InterruptedException {
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        Thread.sleep(2000);
        
        driver.findElement(By.xpath(".//a[contains(text(),'Get a new Rediffmail ID')]")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//input[@placeholder='Enter your full name']")).sendKeys("Kamal");
        driver.findElement(By.xpath("//input[contains(@name, 'login')]")).sendKeys("kamal1234.245");
        driver.findElement(By.xpath("//input[@value='Check availability']")).click();
        
        driver.findElement(By.xpath("//*[@id='newpasswd']")).sendKeys("Kamal@1234");
        driver.findElement(By.xpath("//*[@id='newpasswd1']")).sendKeys("Kamal@1234");
        
        // Day Dropdown
        WebElement dropDownDay = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Day')]"));
        Select d = new Select(dropDownDay);
        d.selectByVisibleText("20");
        
        // Month Dropdown
        WebElement dropDownMon = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Month')]"));
        Select m = new Select(dropDownMon);
        m.selectByVisibleText("JUN");
        
        // Year Dropdown
        WebElement dropDownYear = driver.findElement(By.xpath("//select[contains(@name, 'DOB_Year')]"));
        Select y = new Select(dropDownYear);
        y.selectByVisibleText("2000");
        
        Thread.sleep(3000);
    }

    @Test(priority = 2, dependsOnMethods = "registrationTest")
    public void countryList() {
        WebElement con = driver.findElement(By.id("country"));
        Select c = new Select(con);
        List<WebElement> country = c.getOptions();
        
        System.out.println("country names : ");
        for(WebElement co : country) {
            System.out.println(co.getText() + " , ");
        }
        
        System.out.println("count of countrys : " + country.size());
        
        c.selectByVisibleText("India");
        
        WebElement select = c.getFirstSelectedOption();
        String name = select.getText();
        System.out.println("Selected: " + name);
        
        if(name.equals("India")) {
            System.out.println(" valid ");
        } else {
            System.out.println(" not valid ");
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}