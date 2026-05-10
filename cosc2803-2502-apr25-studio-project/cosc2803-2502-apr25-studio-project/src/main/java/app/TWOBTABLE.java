package app;

public class TWOBTABLE {
    private String stationID;
    private String date;
    private String metric;



   public TWOBTABLE( String stationID, String date, String metric) {
        this.stationID = stationID;
        this.date = date;
        this.metric = metric;
   }
  
   public String getStation() {
      return stationID;
   }

   public String getDate() {
      return date;
   }
    public String getMetric() {
        return metric;
    }

}
