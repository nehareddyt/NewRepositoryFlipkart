package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

//      public void clickElement(WebDriver driver, WebElement element) {
//     try {
//         element.click();
//     } catch (Exception e) {
//         System.out.println("Unable to click element: " + e.getMessage());
//     }
//    }
public void clickElement(WebDriver driver, By locator) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));
        element.click();
    } catch (Exception e) {
        throw new RuntimeException("Unable to click element", e);
    }
}
 
public void sendKeysElement(WebDriver driver, By locator, String text) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
    } catch (Exception e) {
        throw new RuntimeException("Unable to send keys", e);
    }
}

    public void selectDropdown(WebElement element, String visibleText){
    try{
    Select Dropdown = new Select(element);
       Dropdown.selectByVisibleText(visibleText);
    }catch(Exception e){
    System.out.println(e.getMessage());
   }
}
  public void checkBoxes(List<WebElement> ratingCheckboxes, String value){
    
    try{
        for(WebElement ratingCheckbox : ratingCheckboxes){
            String valueText = ratingCheckbox.getText();
            if(value.contains(valueText)){
                ratingCheckbox.click();
                
            }
        }
        }
        
    catch(Exception e){
         System.out.println(e.getMessage());
    }

   }

  /*public void clickElement(ChromeDriver driver, By xpath) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'clickElement'");
  }*/



}
