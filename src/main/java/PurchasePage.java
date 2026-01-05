import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PurchasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By nameInput = By.id("inputName");
    private By purchaseButton = By.cssSelector(".btn-primary");

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
    }

    public void clickPurchaseFlight() {
        wait.until(ExpectedConditions.elementToBeClickable(purchaseButton)).click();
    }
}