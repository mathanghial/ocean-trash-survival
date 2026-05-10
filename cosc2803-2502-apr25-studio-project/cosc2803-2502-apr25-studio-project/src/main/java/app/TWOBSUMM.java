
package app;

public class TWOBSUMM {
    private String state;
    private String metric;



   public TWOBSUMM( String state, String metric) {
        this.state = state;
        this.metric = metric;
   }
  
   public String getState(){
      return state;
   }
   public String getMetric() {
      return metric;
   }


}
