package jquery.definitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import jquery.steps.TestSteps;
import net.serenitybdd.annotations.Managed;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static net.serenitybdd.core.Serenity.getDriver;

public class TestDefinitions extends PageObject {

    TestSteps testSteps = new TestSteps();

    @Before
    public void OpenURL() {
        getDriver().get("https://jqueryui.com/datepicker/");
        getDriver().manage().window().maximize();
    }

    @Given("Cambiar al iframe donde se encuentra el calendario y hacer clic en el campo de seleccion de fecha.")
    public void iframeChange(){
        testSteps.iframeChanges("calendario");
        testSteps.ClickTextFieldDate(false);
    }

    @When("Seleccionar el dia 15 del mes actual.")
    public void SelectDay(){
        testSteps.SelectedDay("actual");
    }

    @When("Navegar hasta el proximo mes y seleccionar el dia 10 del proximo mes.")
    public void SelectDayNextMonth(){
        testSteps.SelectedDay("mes_proximo");
    }

    @Then("Validar que la fecha seleccionada aparece en el campo de texto.")
    public void ValidateDate(){
        testSteps.DateValidate();
    }

    @Given("Intentar ingresar una fecha manualmente en el campo de texto.")
    public void InsertDateManually(){
        testSteps.iframeChanges("calendario");
        testSteps.ClickTextFieldDate(true);
    }

    @Then("Validar que no se permite la edicion manual y que solo es posible seleccionar una fecha desde el calendario.")
    public void ValidateDateInvalide(){
        testSteps.DateValidateInvalide();
    }

}
