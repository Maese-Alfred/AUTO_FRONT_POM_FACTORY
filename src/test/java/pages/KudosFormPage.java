package pages;

import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.interactions.Actions;

@DefaultUrl("/kudos")
public class KudosFormPage extends BasePage {

    @FindBy(xpath = "//*[@data-testid='select-from']")
    private WebElement selectFromElement;

    @FindBy(xpath = "//*[@data-testid='select-to']")
    private WebElement selectToElement;

    @FindBy(xpath = "//*[@data-testid='select-category']")
    private WebElement selectCategoryElement;

    @FindBy(xpath = "//*[@data-testid='textarea-message']")
    private WebElement messageTextArea;

    @FindBy(xpath = "//*[@data-testid='slider-container']")
    private WebElement sliderContainer;

    @FindBy(xpath = "//*[@data-testid='slider-thumb']")
    private WebElement sliderThumb;

    public void waitForForm() {
        waitFor(ExpectedConditions.urlContains("/kudos"));
        waitForVisible(selectFromElement);
    }

    public void selectFrom(String emailValue) {
        waitForVisible(selectFromElement);
        new Select(selectFromElement).selectByValue(emailValue);
    }

    public void selectTo(String emailValue) {
        waitForVisible(selectToElement);
        new Select(selectToElement).selectByValue(emailValue);
    }

    public void selectCategory(String value) {
        waitForVisible(selectCategoryElement);
        new Select(selectCategoryElement).selectByVisibleText(value);
    }

    public void writeMessage(String message) {
        typeText(messageTextArea, message);
    }

    public void dragSliderToSend() {
        waitForVisible(sliderContainer);
        int containerWidth = sliderContainer.getSize().getWidth();
        int thumbWidth = sliderThumb.getSize().getWidth();
        int dragDistance = containerWidth - thumbWidth - 5;
        new Actions(getDriver())
                .clickAndHold(sliderThumb)
                .moveByOffset(dragDistance, 0)
                .release()
                .perform();
    }
}
