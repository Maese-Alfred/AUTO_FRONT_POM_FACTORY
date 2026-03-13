package pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import java.time.Duration;

@DefaultUrl("/kudos/list")
public class KudosTablePage extends BasePage {

    @FindBy(xpath = "//table[contains(@class, 'w-full') and contains(@class, 'min-w-[640px]')]")
    private WebElementFacade tablaDeKudos;

    public void waitForTable() {
        withTimeoutOf(Duration.ofSeconds(3))
                .waitFor(tablaDeKudos)
                .waitUntilVisible();
    }

    public boolean isKudoVisible(String mensaje) {
        String xpathMensaje = String.format("//table//td[contains(text(), '%s')]", mensaje);

        try {
            return withTimeoutOf(Duration.ofSeconds(3))
                    .find(By.xpath(xpathMensaje))
                    .isVisible();
        } catch (Exception e) {
            return false;
        }
    }
}