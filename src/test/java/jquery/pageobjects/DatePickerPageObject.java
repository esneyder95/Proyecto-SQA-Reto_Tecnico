package jquery.pageobjects;

import jquery.utils.ConversionMonth;
import jquery.utils.InteractorTime;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DatePickerPageObject extends PageObject {

    private String MonthCurrent = null;
    private String YearCurrent = null;
    private String DayCurrent = null;
    String DayCalendar = "//table[@class='ui-datepicker-calendar']/tbody";

    private By Month = By.className("ui-datepicker-month");
    private By Year = By.className("ui-datepicker-year");
    private By TextFieldDate = By.xpath("//input[@id='datepicker']");
    private By Calendar = By.id("ui-datepicker-div");

    WebDriverWait ExpliciTime = new WebDriverWait(getDriver(), Duration.ofSeconds(30));

    InteractorTime interactorTime = new InteractorTime();

    public void iframeChangeDate(String iframeType){


        switch (iframeType){

            case "principal":
                getDriver().switchTo().defaultContent();
            break;

            case "calendario":
                WebElement iframeElement = getDriver().findElement(By.xpath("//iframe[@class='demo-frame']"));
                try{
                    ExpliciTime.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeElement));
                }catch(Exception e) {
                    Assert.fail("iframe no encontrado, o no cargo correctamente.");
                }
            break;
        }
    }

    public void ClickTextFieldDate(Boolean DateManually){

        try{
            ExpliciTime.until(ExpectedConditions.elementToBeClickable(TextFieldDate));
        }catch(Exception e){
            Assert.fail("Campo de texto de fecha no encontrado o no se cargo correctamente.");
        }

        if(!DateManually){

            try{
                getDriver().findElement(TextFieldDate).click();
            }catch(Exception e){
                Assert.fail("Campo de texto de fecha no se puede seleccionar.");
            }

        }else{

            try{
                getDriver().findElement(TextFieldDate).sendKeys("ABCabc123,.-/*");
            }catch(Exception e){
                Assert.fail("Campo de texto de fecha no se puede seleccionar.");
            }

        }

    }

    public void SelectDay(String monthDate){

        try{
            ExpliciTime.until(ExpectedConditions.attributeContains(Calendar,"display", "block"));
        }catch (Exception e){
            Assert.fail("El calendario no se desplego luego de seleccionar el campo de texto de fecha.");
        }

        switch (monthDate){

            case "actual":
                MonthCurrent = getDriver().findElement(Month).getText();
                YearCurrent = getDriver().findElement(Year).getText();
                DayCurrent = "15";
                for (int i = 1; i < 12; i++){
                    for(int j = 1; j < 8; j++){

                        try{
                            if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getText().equals("15")){
                                getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).click();
                                j = 8;
                                i = 12;
                            }
                        }catch(Exception e){
                            Assert.fail("El dia 15 no se encontro en el calendario.");
                        }

                    }
                }
            break;

            case "mes_proximo":
                MonthCurrent = getDriver().findElement(Month).getText();
                YearCurrent = getDriver().findElement(Year).getText();
                By NextMonth = By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']");
                try {
                    ExpliciTime.until(ExpectedConditions.elementToBeClickable(NextMonth));
                    getDriver().findElement(NextMonth).click();
                }catch (Exception e){
                    Assert.fail("El boton de next no se encontro habilitado");
                }
                for(int i = 0; i < 30; i++){
                    if(!MonthCurrent.equals(getDriver().findElement(Month).getText())){
                        MonthCurrent = getDriver().findElement(Month).getText();
                        i = 31;
                    }else if(i == 29){
                        Assert.fail("El mes no se cambio despues de darle next para cambiarlo");
                    }
                    interactorTime.esperaMilis(1000);
                }
                DayCurrent = "10";
                for (int i = 1; i < 12; i++){
                    for(int j = 1; j < 8; j++){

                        try{
                            if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getText().equals("10")){
                                getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).click();
                                j = 8;
                                i = 12;
                            }
                        }catch(Exception e){
                            Assert.fail("El dia 10 no se encontro en el calendario.");
                        }

                    }
                }
            break;

        }

    }

    public void DateValidate(){

        try{
            ExpliciTime.until(ExpectedConditions.attributeContains(Calendar,"display", "none"));
            getDriver().findElement(TextFieldDate).click();
            ExpliciTime.until(ExpectedConditions.attributeContains(Calendar,"display", "block"));
        }catch (Exception e){
            Assert.fail("El calendario no se desplego luego de seleccionar el campo de texto de fecha.");
        }

        for (int i = 1; i < 12; i++){
            for(int j = 1; j < 8; j++){

                try{
                    if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getAttribute("class")
                            .equals("  ui-datepicker-current-day")){
                        if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getAttribute("data-month")
                                .equals(ConversionMonth.MonthNumber(MonthCurrent))){
                            if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getAttribute("data-year")
                                    .equals(YearCurrent)){
                                if(getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]/a")).getAttribute("data-date")
                                        .equals(DayCurrent)){
                                    j = 8;
                                    i = 12;
                                    Assert.assertTrue(true);
                                }
                                else{
                                    Assert.fail("El dia guardado : " + getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]/a")).getAttribute("data-date")
                                            + " no coincide con el que se deseo guardar");
                                }
                            }else{
                                Assert.fail("El año guardado : " + getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getAttribute("data-year")
                                        + " no coincide con el que se deseo guardar");
                            }
                        }else{
                            Assert.fail("El mes guardado : " + getDriver().findElement(By.xpath(DayCalendar + "/tr[" + i + "]" + "/td[" + j + "]")).getAttribute("data-month")
                                    + " no coincide con el que se deseo guardar.");
                        }
                    }
                }catch(Exception e){
                    Assert.fail("No se guardo ninuguna fecha");
                }

            }
        }

    }

    public void DateValidateInvalide(){

        WebDriverWait ExpliciTimeTestInvalide = new WebDriverWait(getDriver(), Duration.ofSeconds(5));

        try{
            ExpliciTimeTestInvalide.until(ExpectedConditions.attributeContains(Calendar,"display", "none"));
            getDriver().findElement(TextFieldDate).click();
            ExpliciTimeTestInvalide.until(ExpectedConditions.attributeContains(Calendar,"display", "none"));
        }catch (Exception e){
            Assert.assertTrue(true);
        }

    }

}
