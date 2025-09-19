package jquery.utils;

public class ConversionMonth {

    public static String MonthNumber( String MonthString){
        String NumMonth = switch (MonthString) {

            case "January" -> "0";
            case "February" -> "1";
            case "March" -> "2";
            case "April" -> "3";
            case "May" -> "4";
            case "June" -> "5";
            case "July" -> "6";
            case "August" -> "7";
            case "September" -> "8";
            case "October" -> "9";
            case "November" -> "10";
            case "December" -> "11";
            default -> null;

        };

        return NumMonth;
    }

}
