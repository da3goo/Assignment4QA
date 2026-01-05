import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {

        final String RESET = "\u001B[0m";
        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";

        WebDriver driver = null;

        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            System.out.println("Starting POM Test for BlazeDemo...");

            HomePage homePage = new HomePage(driver);
            homePage.open();
            Thread.sleep(3000);
            homePage.clickFindFlights();
            System.out.println("Found flights.");
            Thread.sleep(3000);


            ReservePage reservePage = new ReservePage(driver);
            Thread.sleep(3000);
            reservePage.chooseFirstFlight();

            System.out.println("Flight selected.");

            PurchasePage purchasePage = new PurchasePage(driver);
            Thread.sleep(3000);
            purchasePage.enterName("Test Student");
            purchasePage.clickPurchaseFlight();
            Thread.sleep(3000);
            System.out.println("Personal info entered and submitted.");

            ConfirmationPage confirmationPage = new ConfirmationPage(driver);
            String actualTitle = confirmationPage.getPageTitle();
            Thread.sleep(3000);
            String expectedTitle = "BlazeDemo Confirmation";


            if(actualTitle.equals(expectedTitle)) {
                System.out.println(GREEN + "[PASSED] Checkpoint passed: Title is " + actualTitle + RESET);
            } else {
                System.out.println(RED + "[FAILED] Expected " + expectedTitle + " but got " + actualTitle + RESET);
            }

            Thread.sleep(3000);

        } catch (Exception e) {
            System.err.println(RED + "[ERROR] Test failed: " + e.getMessage() + RESET);
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println(GREEN + "[INFO] Browser closed." + RESET);
            }
        }
    }
}