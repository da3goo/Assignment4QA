import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ReservePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By firstFlightButton = By.xpath("(//input[@type='submit'])[1]");

    public ReservePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void chooseFirstFlight() {
        wait.until(ExpectedConditions.elementToBeClickable(firstFlightButton)).click();
    }
}