package app;

public class ClimateData {
    //loation feilds
    private String site;
    private String name;
    private double lat;
    private String state;
    private String region;

    //observation feilds
    private String location;
    private String dmy;
    private String metricValue;
    private String quality;
    private int daysmeasured;
    private String maxTemp;
    private String maxQuality;
    private String minTemp;
    private String minQuality;
    
    //temp
    public ClimateData(String site, String name, double lat, String state, String region, String location, String dmy,
     String maxTemp,  String minTemp, String maxQuality,  String minQuality) {
        this.site = site;
        this.name = name;
        this.lat = lat;
        this.state = state;
        this.region = region;
        this.location = location;
        this.dmy = dmy;
        this.maxTemp = maxTemp;
        this.maxQuality = maxQuality;
        this.minTemp = minTemp;
        this.minQuality = minQuality;
    }

    //humdity
    public ClimateData(String site, String name, double lat, String state, String region, String location, String dmy,
     String humidty, String quality) {
        this.site = site;
        this.name = name;
        this.lat = lat;
        this.state = state;
        this.region = region;
        this.location = location;
        this.dmy = dmy;
        this.metricValue = humidty + "%";
        this.quality = quality;
    }
    
    //rainfall
    public ClimateData(String site, String name, double lat, String state, String region, String location, String dmy,
     String percipition, String quality, int daysmeasured) {
        this.site = site;
        this.name = name;
        this.lat = lat;
        this.state = state;
        this.region = region;
        this.location = location;
        this.dmy = dmy;
        this.metricValue = percipition + " mm";
        this.quality = quality;
        this.daysmeasured = daysmeasured;
    }

    //getters
    public String getSite() {
        return site; 
    }
    public String getName() {
        return name; 
    }
    public double getLat () {
        return lat;
    }
    public String getState() {
        return state; 
    }
    public String getRegion() {
        return region; 
    }
    public String getLocation() {
        return location; 
    }
    public String getDMY() {
        return dmy; 
    }
    public String getMetric() {
        return metricValue; 
    }
    public String getQuality() {
        return quality; 
    }
    public String getMaxTemp() {
        return maxTemp;
    }
        public String getMinTemp() {
        return minTemp;
    }
        public String getMaxQuality() {
        return maxQuality;
    }
        public String getMinQuality() {
        return minQuality;
    }
    public int getRainDays() {
        return daysmeasured; 
    }
}
