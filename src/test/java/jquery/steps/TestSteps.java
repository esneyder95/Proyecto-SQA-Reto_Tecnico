package jquery.steps;

import jquery.pageobjects.DatePickerPageObject;

public class TestSteps {

    DatePickerPageObject datePickerPageObject = new DatePickerPageObject();

    public void iframeChanges(String iframeType){
        datePickerPageObject.iframeChangeDate(iframeType);
    }

    public void ClickTextFieldDate(Boolean DateManually){
        datePickerPageObject.ClickTextFieldDate(DateManually);
    }

    public void SelectedDay(String monthDate){
        datePickerPageObject.SelectDay(monthDate);
    }

    public void DateValidate(){
        datePickerPageObject.DateValidate();
    }

    public void DateValidateInvalide(){
        datePickerPageObject.DateValidateInvalide();
    }

}
