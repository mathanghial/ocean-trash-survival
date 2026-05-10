package app;

public class THREEB {
private String avgMinTemp;
private String avgMaxTemp;
private String precipitation;
private String evaporation;
private String humidity;
private String sunshine;
private String okta;

    public THREEB(String avgMinTemp, String avgMaxTemp, String precipitation, String evaporation, String humidity, String sunshine, String okta){
        this.avgMaxTemp =  avgMaxTemp;
        this.avgMinTemp = avgMinTemp;
        this.precipitation = precipitation;
        this.evaporation = evaporation;
        this.humidity = humidity;
        this.sunshine = sunshine;
        this.okta = okta;

    }

    public String getAvgMaxTemp(){
        return avgMaxTemp;
    }
    public String getAvgMinTemp(){
        return avgMinTemp;
    }
    public String getPrecipitation(){
        return precipitation;
    }
    public String getEvaporation(){
        return evaporation; 
    }
    public String getHumidity(){
        return humidity;
    }
    public String getSunshine(){
        return sunshine;
    }
    public String getOkta(){
        return okta;
    }

    
}
