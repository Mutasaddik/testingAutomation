package practice.testClass1;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class FirstTest extends BaseMethodTest {

    @Test (priority = 0)

    public void checkTitleShouldMatch() {
        Assert.assertEquals(driver.getTitle(), "Swag Labs", "Title Matched");
    }

    @Test (priority = 2)
    public void checkLoginOkay() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

    }

    @Test (priority = 1)
    public void checkWithoutUserNameLoginFailed() {

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        String errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']")).getText().trim();
        Assert.assertEquals(errorMessage, "Epic sadface: Username is required", "Expected Message Showed");

    }


}
