package pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public abstract class BasePage extends PageObject {

    protected void clickElement(WebElement element) {
        waitFor(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void typeText(WebElement element, String text) {
        WebElement readyElement = waitFor(ExpectedConditions.elementToBeClickable(element));
        String tagName = readyElement.getTagName().toLowerCase();
        if ("input".equals(tagName) || "textarea".equals(tagName)) {
            readyElement.clear();
        }
        readyElement.sendKeys(text);
    }

    protected void waitForVisible(WebElement element) {
        waitFor(ExpectedConditions.visibilityOf(element));
    }
}

