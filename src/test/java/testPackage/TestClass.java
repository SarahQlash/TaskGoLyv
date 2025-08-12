package testPackage;

import com.golyv.Navigation;
import engine.Bot;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Instant;

import static com.golyv.Navigation.searchBox;

public class TestClass extends TestMethods {
    /**
     * Open Google Chrome
     * Search for to [<a href= find flight options from Cairo to Marsa Alam />]
     * Assert First result title should be [Flights to Marsa Alam]
     * Close Google Chrome
     */
    @Test(description = "Given I am opening Google Chrome " +
            "When I searching for a flight from (Cairo to Marsa Alam)" +
            "Then the First result title should be [Flights to Marsa Alam]" +
            "And I close Google Chrome")

    public void searchFor() {
        Navigation navigation = new Navigation(driver);
        navigation.navigateToPage();
        By searchBox = Navigation.searchBox;
        bot.sendKeys(searchBox, "Flights from Cairo to Marsa Alam" + Keys.ENTER);
        By resultLink = By.xpath("//div[@data-text-ad='1']");
    }

    @Test(description = "Given I am opening Google Chrome " +
            "When I searching for the weather of Marsa Alam)" +
            "Then the result title should be [ Marsa Alam]" +
            "And I close Google Chrome")

    public void searchForWeather() {
        Navigation navigation = new Navigation(driver);
        navigation.navigateToPage();
        By searchBox = Navigation.searchBox;
        bot.sendKeys(searchBox, "the weather in Marsa Alam" + Keys.ENTER);
        String location = bot.getText(By.xpath("//div[@id='taw']//span[@class='BBwThe']"));
        Assert.assertEquals(location, "Marsa Alam", "The location displayed is not Marsa Alam");
    }

    @Test(description = "Given I am opening Google Chrome " +
            "When I searching for restaurants near Marsa Alam)" +
            "Then the result title should be [Restaurants in Marsa Alam]" +
            "And I close Google Chrome")

    public void searchForResturants(){
        Navigation navigation = new Navigation(driver);
        navigation.navigateToPage();
        By searchBox = Navigation.searchBox;
        bot.sendKeys(searchBox, "restaurant near Marsa Alam" + Keys.ENTER);
        Bot locate = bot.click(By.xpath("//div[@data-snc='YVXabd']//a[@jsname='UWckNb']"));
        Bot filterRate = bot.click(By.xpath("//input[@value='TRAVELER_RATING_MEDIUM']"));
        Bot filterApply = bot.click(By.xpath("//button[@class='rmyCe _G B- z _S c Wc wSSLS jWkoZ sOtnj VauJM']"));

    }
}
