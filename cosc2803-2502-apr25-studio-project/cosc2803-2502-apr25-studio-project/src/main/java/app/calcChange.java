package app;

public class calcChange {
    private double percentageChangeAvgMinTemp;
    private double percentageChangeAvgMaxTemp;
    private double percentageChangePrecipitation;
    private double percentageChangeEvaporation;
    private double percentageChangeHumidity;
    private double percentageChangeSunshine;
    private double percentageChangeOkta;
    

    public static ChangeResult comparison(THREEB period1, THREEB period2) {
        ChangeResult changes = new ChangeResult();

        double avgMinTempChange = Double.parseDouble(period2.getAvgMinTemp()) - Double.parseDouble(period1.getAvgMinTemp());
        changes.setPercentageChangeAvgMinTemp((avgMinTempChange / Double.parseDouble(period1.getAvgMinTemp())) * 100);

        double avgMaxTempChange = Double.parseDouble(period2.getAvgMaxTemp()) - Double.parseDouble(period1.getAvgMaxTemp());
        changes.setPercentageChangeAvgMaxTemp((avgMaxTempChange / Double.parseDouble(period1.getAvgMaxTemp())) * 100);

        double precipitationChange = Double.parseDouble(period2.getPrecipitation()) - Double.parseDouble(period1.getPrecipitation());
        changes.setPercentageChangePrecipitation((precipitationChange / Double.parseDouble(period1.getPrecipitation())) * 100);

        double evaporationChange = Double.parseDouble(period2.getEvaporation()) - Double.parseDouble(period1.getEvaporation());
        changes.setPercentageChangeEvaporation((evaporationChange / Double.parseDouble(period1.getEvaporation())) * 100);

        double humidityChange = Double.parseDouble(period2.getHumidity()) - Double.parseDouble(period1.getHumidity());
        changes.setPercentageChangeHumidity((humidityChange / Double.parseDouble(period1.getHumidity())) * 100);

        double sunshineChange = Double.parseDouble(period2.getSunshine()) - Double.parseDouble(period1.getSunshine());
        changes.setPercentageChangeSunshine((sunshineChange / Double.parseDouble(period1.getSunshine())) * 100);

        double oktaChange = Double.parseDouble(period2.getOkta()) - Double.parseDouble(period1.getOkta());
        changes.setPercentageChangeOkta((oktaChange / Double.parseDouble(period1.getOkta())) * 100);

        return changes;
        
    }
    public double getPercentageChangeAvgMinTemp() {
        return percentageChangeAvgMinTemp;
    }
 }
    

