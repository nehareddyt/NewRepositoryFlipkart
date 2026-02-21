package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


//import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
//@Test
@Test


public void testCase01(){
    driver.get("https://www.flipkart.com/");
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    try {
        Thread.sleep(4000);
    } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }

    
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]")));
    Wrappers wrapper = new Wrappers();
//wrapper.clickElement(driver, driver.findElement(By.xpath("//span[@class='b3wTlE']")));
//wrapper.clickElement(driver, By.xpath("//button[text()='✕']"));


  //  wrapper.clickElement(driver, driver.findElement(By.xpath("(//div[@class='Afujtw']//input)[1]")));
  //  wrapper.sendKeysElement(driver, driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]")), "Washing Machine");   
      wrapper.sendKeysElement(driver, By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"), "Washing Machine");   
      
      By popularityLocator = By.xpath("//div[text()='Popularity']");
      wait.until(ExpectedConditions.elementToBeClickable(popularityLocator));
     wrapper.clickElement(driver, popularityLocator);
     System.out.println("Clicked on popularity filter");
     System.out.println("waits ");
    

       By ratingLocator = By.xpath("//span[@class='CjyrHS']//div");

//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.visibilityOfElementLocated(ratingLocator));

List<WebElement> ratings = driver.findElements(ratingLocator);

int count = 0;

for (int i = 0; i < ratings.size(); i++) {

    // re-fetch every time to avoid stale
    ratings = driver.findElements(ratingLocator);

    String ratingText = ratings.get(i).getText().trim();

    try {
        double ratingValue = Double.parseDouble(ratingText);
        if (ratingValue <= 4.0) {
            count++;
        }
    } catch (Exception e) {
        // ignore parsing errors
    }
}

System.out.println("Items with rating <= 4 stars: " + count);
       
   

}
    @Test
    public void testCase02(){       
    driver.get("https://www.flipkart.com/");    
    try {
        Thread.sleep(4000);
    } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    Wrappers wrapper = new Wrappers();

   // wrapper.clickElement(driver, driver.findElement(By.xpath("(//div[@class='Afujtw']//input)[1]")));
    wrapper.sendKeysElement(driver, By.name("q"), "iPhone");   
    System.out.println("Searched for iPhone");
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
        By.xpath("//div[contains(@class,'ZFwe0M')]")));
        
  
    
    
/*List<WebElement> discountvalue = driver.findElements(By.xpath("//div[@class='HQe8jr']"));
    for(WebElement discountValue: discountvalue){
        String discount = discountValue.getText();
       double discountValueAll = Double.parseDouble(discount.replace("%", ""));
             if(discountValueAll>17) {
                    List<WebElement> productNames = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
    for(WebElement productName: productNames){
        String name = productName.getText();
       
            System.out.println(name + " " + discountValueAll);
            // System.out.println(discountValueAll);
        }

             }  

           
        }*/

       List<WebElement> products =
            driver.findElements(By.xpath("//div[contains(@class,'ZFwe0M')]"));
System.out.println("Products found: " + products.size());
    for(WebElement product : products){

        try{

            String title = product.findElement(
                    By.xpath(".//div[contains(@class,'RG5Slk')]"))
                    .getText();

            // String discountText = product.findElement(
            //         By.xpath(".//div[contains(text(),'% off')]"))
            //         .getText();
            String discountText = product.findElement(
        By.xpath(".//div[contains(@class,'HQe8jr')]//span"))
        .getText();


            // double discount =
            //         Double.parseDouble(discountText.replace("% off",""));

            double discount =
        Double.parseDouble(discountText.replaceAll("[^0-9]", ""));
System.out.println(title + " -> " + discount + "%");

            if(discount > 17){
                System.out.println(title + " -> " + discount + "%");
            }

        }catch(Exception e){
            // Some items may not have discounts
        }
    }


    }
    //div[@class='HQe8jr']
   

    @Test
    public void testCase03(){   
    driver.get("https://www.flipkart.com/");
    try {
        Thread.sleep(4000);
    } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    Wrappers wrapper = new Wrappers();
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   // wrapper.clickElement(driver, driver.findElement(By.xpath("//button[text()='✕']")));
        
    wrapper.sendKeysElement(driver, By.name("q"), "Coffee Mug");
     //   WebElement checkoxElement = driver.findElement(By.xpath(""));
        String value = "4★ & above";
            List<WebElement> checkoxElements = driver.findElements(By.xpath("//div[@class='Za3X8s']//div[contains(@class,'tx4xZf')]"));
        wrapper.checkBoxes(checkoxElements, value);
                 System.out.println("Checked the 4 stars and above filter");

               

wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
        By.xpath("//div[contains(@class,'lvJbLV')]//div[@class='nZIRY7']//div[@class='RGLWAk']")));
        
  

        List<WebElement> products =
            driver.findElements(By.xpath("//div[contains(@class,'lvJbLV')]//div[@class='nZIRY7']//div[@class='RGLWAk']"));

    // for (int i = 0; i < products.size(); i++) { 
    //     WebElement product = products.get(i);

    //         String title = product.findElement(
    //                 By.xpath("//div[contains(@class,'lvJbLV')]//div[@class='nZIRY7']//div[@class='RGLWAk']//a[@class='pIpigb']"))
    //                 .getAttribute("title");

    //         String image = product.findElement(
    //                 By.xpath("//div[contains(@class,'lvJbLV')]//div[@class='nZIRY7']//div[@class='RGLWAk']//img[@class='UCc1lI']")).getAttribute("src");
    //                 if(i==5){
    //                     System.out.println(title + " -> " + image);
    //                     break;
    //                 }
    //             }
    for (int i = 0; i < Math.min(5, products.size()); i++) {

    WebElement product = products.get(i);

    try {

        String title = product.findElement(
                By.xpath(".//a[@class='pIpigb']"))
                .getAttribute("title");

        String image = product.findElement(
                By.xpath(".//img[contains(@class,'UCc1lI')]"))
                .getAttribute("src");

        System.out.println(title + " -> " + image);

    } catch (Exception e) {
        // ignore
    }
}
    }


     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

      //  WebDriverManager.chromedriver().setup();
driver = new ChromeDriver(options);


        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}