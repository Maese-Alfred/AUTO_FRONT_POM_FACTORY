package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Steps;
import pages.KudosFormPage;
import pages.KudosTablePage;
import pages.NavBarPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SendKudoStepDefinitions {

    @Steps
    NavBarPage navBarPage;

    @Steps
    KudosFormPage kudosFormPage;

    @Steps
    KudosTablePage kudosTablePage;

    @Dado("que el colaborador se encuentra en la pagina principal")
    public void elColaboradorNavegaALaPaginaPrincipal() {
        navBarPage.open();
    }

    @Cuando("accede a la sección de Kudos")
    public void accedeALaSeccionDeKudos() {
        navBarPage.goToKudosPage();
        kudosFormPage.waitForForm();
    }

    @Cuando("selecciona como remitente {string}")
    public void seleccionaComoRemitente(String email) {
        kudosFormPage.selectFrom(email);
    }

    @Cuando("selecciona como destinatario {string}")
    public void seleccionaComoDestinatario(String email) {
        kudosFormPage.selectTo(email);
    }

    @Cuando("selecciona la categoría {string}")
    public void seleccionaLaCategoria(String categoria) {
        kudosFormPage.selectCategory(categoria);
    }

    @Cuando("escribe el mensaje {string}")
    public void escribeElMensaje(String mensaje) {
        kudosFormPage.writeMessage(mensaje);
    }

    @Cuando("desliza el slider para enviar el kudo")
    public void deslizaElSliderParaEnviar() {
        kudosFormPage.dragSliderToSend();
    }


    @Entonces("el kudo con mensaje {string} aparece en la lista de kudos")
    public void elKudoApareceEnLaLista(String mensaje) {
        navBarPage.goToExplorarKudos();
        kudosTablePage.waitForTable();
        assertTrue(kudosTablePage.isKudoVisible(mensaje),
                "El kudo con mensaje '" + mensaje + "' no fue encontrado en la lista.");
    }
}
