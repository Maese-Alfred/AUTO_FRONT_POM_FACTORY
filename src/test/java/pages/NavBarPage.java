package pages;

import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

@DefaultUrl("/")
public class NavBarPage extends BasePage {

    private static final By[] KUDOS_CTA_SELECTORS = new By[]{
            By.xpath("//button[normalize-space(text())='Acceder']")
    };

    private static final By[] EXPLORE_CTA_SELECTORS = new By[]{
            By.xpath("//button[normalize-space(text())='Explorar Kudos']")
    };

    public void goToKudosPage() {
        clickFirstVisibleAndEnabled(KUDOS_CTA_SELECTORS);
        waitFor(ExpectedConditions.urlContains("/kudos"));
    }

    public void goToExplorarKudos() {
        clickFirstVisibleAndEnabled(EXPLORE_CTA_SELECTORS);
        waitFor(ExpectedConditions.urlContains("/kudos/list"));
    }

    private void clickFirstVisibleAndEnabled(By[] candidates) {
        for (By selector : candidates) {
            List<WebElement> matches = getDriver().findElements(selector);
            for (WebElement element : matches) {
                if (element.isDisplayed() && element.isEnabled()) {
                    clickElement(element);
                    return;
                }
            }
        }
        throw new NoSuchElementException("No se encontro un CTA navegable en el navbar con los selectores configurados.");
    }
}
