package app;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST3B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3B.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 3.2</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        //Fletcher's CSS
        html = html + "<link rel='stylesheet' type='text/css' href='STB.css' />";
        //Get the dropdown icon for topnav
        html = html + "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>";
        html = html + "<meta charset='UTF-8'>";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
        <div class="topnav">
            <a style="padding: 0px; padding-left: 10px;" href="/"><img src="logo.png" alt="Logo" width="140" height="62"></a>
            <div class="topnav-right">
                <div class="dropdown">
                    <button class="dropbtn">Similarities 
                    <i class="fa fa-caret-down"></i>
                    </button>
                    <div class="dropdown-content">
                        <a href="/page3A.html">Similarities In Stations</a>
                        <a href="/page3B.html">Similarities In Metrics</a>
                        <a href="/page3C.html">How Metrics Impact Eachother</a>
                    </div>
                </div>
                <div class="dropdown">
                    <button class="dropbtn">Focused View 
                    <i class="fa fa-caret-down"></i>
                    </button>
                    <div class="dropdown-content">
                        <a href="/page2A.html">By Station</a>
                        <a href="/page2B.html">By Metric</a>
                    </div>
                </div>
                <div class="dropdown">
                    <button class="dropbtn">Dataset 
                    <i class="fa fa-caret-down"></i>
                    </button>
                    <div class="dropdown-content">
                        <a href="/equipment.html">Data Overview</a>
                        <a href="/page2C.html">Threats to Data</a>
                    </div>
                </div>
                <a href="/mission.html">Mission Statment</a>
            </div>
        </div> 
        """;

           // Add header content block
        html = html + """
            <div class='header'>    
                <ul class='breadcrumb'>
                    <li><a href='/'>Home</a></li>
                    <li><a href='/pageSimilaritiesView.html'>Similiarities</a></li>
                    <li>Between Climate Metrics</li>
                </ul>
                <h1>Similarities and Change between Climate Metrics</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Info Topbar
        html = html + """
                <div class='topbar'>
                <p>Use the filters on the left to compare the change between climate metrics over two set periods.<br>
                Choose a reference metric, a location to compare data for, 2 date ranges and how many metrics you wish to compare.<br>

                </p>
                </div>
                <hr>
            """;


        html = html + "<div class='row'>"
                    + "<div class='sidebar'>"
                    + "<form method = 'post' action='/page3B.html'>" 
                    + "<h3>Filter</h3>";

        html = html + """
                    <label for='referenceMetric_drop'>Reference Climate Metric <span class='tooltip'>?
                        <span class='tooltiptext'>Choose the measurement to be the reference for the comparison
                    </span></label><br>
                    <select name='metric' required>
                        <option value=''>Select One</option>
                        <option value='humidity'>Humidity</option>
                        <option value='precipitation'>Precipitation</option>
                        <option value='avgMaxTemp'>Max Temperature</option>
                        <option value='avgMinTemp'>Min Temperature</option>
                        <option value='sunshine'>Sunshine</option>
                        <option value='evaporation'>Evaporation</option>
                        <option value='okta'>Cloud Coverage</option>
                    </select>

                    <br><br>

                    <label for='station'>Weather Station<span class='tooltip'>?
                        <span class='tooltiptext'>Select a weather station to view its climate data
                    </span></label>
                    <br>
                    <select id='station' name='station' required>  
                """;
        html = html + locations();
        html = html + "</select><br>";
        html = html + """
                    <label>Time Period<span class='tooltip'>?
                        <span class='tooltiptext'>Choose one filter for time period
                    </span></label>
                    <br><br>
                    <label>Year Range<span class='tooltip'>?
                        <span class='tooltiptext'>Select a start and end year</span>
                    </span></label>
                    <br>
                    <input type='number' name='start_year' style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    TO
                    <input type='number' name='end_year' style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    <br>
                    OR<br><br>
                    <label>First Date Range<span class='tooltip'>?
                        <span class='tooltiptext'>Select a start and end date for the first period
                    </span></label>
                    <br>
                    <input type='date' name='startDate1' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    TO
                    <input type='date' name='endDate1' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    <br>

                    <label>Second Date Range<span class='tooltip'>?
                        <span class='tooltiptext'>Select a start and end date for the second period
                    </span></label>
                    <br>
                    <input type='date' name='startDate2' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    TO
                    <input type='date' name='endDate2' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    <br>

                    OR <br><br>
                    <label>Decade<span class='tooltip'>?
                        <span class='tooltiptext'>Select a decade
                    </span></label>
                    <br>
                     <input type='number' name='decade'  style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    <br>
                    <label>Number of Similar Weather Station<span class='tooltip'>?
                        <span class='tooltiptext'>Enter a positive numeric value
                    </span></label>
                    <br>
                    <input type='number' name='num_WeatherStation'  min='1' max='6' placeholder='Value' required>

                    <br><br>
                    <button type='submit' class='apply'>Apply</button>
                    <button type='reset' class='reset'>Reset</button>
                    </form>
                </div>
            """;

        String referenceMetric = context.formParam("metric");  
        String location = context.formParam("station");
        String startDate1 = context.formParam("startDate1");
        String endDate1 = context.formParam("endDate1");
        String startDate2 = context.formParam("startDate2");
        String endDate2 = context.formParam("endDate2");
        String numMetricsStr = context.formParam("num_WeatherStation");
        int numMetrics;

        System.out.println("Reference Metric: " + referenceMetric);
        System.out.println("Location: " + location);
        System.out.println("Start Date 1: " + startDate1);
        System.out.println("End Date 1: " + endDate1);
        System.out.println("Start Date 2: " + startDate2);
        System.out.println("End Date 2: " + endDate2);
        System.out.println("Number of Metrics: " + numMetricsStr);

        if (numMetricsStr == null || numMetricsStr.isEmpty()) {
            numMetrics = 3; //add a default value in case of error
            System.err.println("Number of metrics not provided, defaulting to 3.");
        } else {
            try {
                numMetrics = Integer.parseInt(numMetricsStr);
            } catch (NumberFormatException e) {
                numMetrics = 3; //if parsing fails add a default value
                System.err.println("Number of metrics is invalid, defaulting to 3.");
            }
        }

       

        html = html + "<div class='mainboxfill'>";
        html = html + "<h3>Table</h3>";

        ArrayList<THREEB> period1Data = outputPeriod1(location, startDate1, endDate1);
        ArrayList<THREEB> period2Data = outputPeriod2(location, startDate2, endDate2);

         if (!period1Data.isEmpty() && !period2Data.isEmpty()) {
            THREEB period1 = period1Data.get(0);
            THREEB period2 = period2Data.get(0);
         
            ChangeResult changes = calcChange.comparison(period1, period2);
            List<MetricComparison> comparisons = new ArrayList<>();

        addComparison(comparisons, "AvgMinTemp", changes.getPercentageChangeAvgMinTemp(), referenceMetric);
        addComparison(comparisons, "AvgMaxTemp", changes.getPercentageChangeAvgMaxTemp(), referenceMetric);
        addComparison(comparisons, "Precipitation", changes.getPercentageChangePrecipitation(), referenceMetric);
        addComparison(comparisons, "Evaporation", changes.getPercentageChangeEvaporation(), referenceMetric);
        addComparison(comparisons, "Humidity", changes.getPercentageChangeHumidity(), referenceMetric);
        addComparison(comparisons, "Sunshine", changes.getPercentageChangeSunshine(), referenceMetric);
        addComparison(comparisons, "Okta", changes.getPercentageChangeOkta(), referenceMetric);

        comparisons.sort(Comparator.comparingDouble(MetricComparison::getDifference));

        html += "<table border='1'><tr><th>Metric</th><th>" + startDate1 + " to " + endDate1 + "</th><th>" + startDate2 + " to " + endDate2 + "</th><th>Percentage Change</th></tr>";

        for (int i = 0; i < Math.min(numMetrics, comparisons.size()); i++) {
            MetricComparison comparison = comparisons.get(i);
            html = html + tableRowForMetric(comparison, period1, period2, changes);
        }
            html = html + "</table>";
        } else {
            html = html + "<p>No data available to display.</p>";
        }

        html = html + "</div>";
        html = html + "</div>";       




        // Footer
        html = html + """
            <div class='footer'>
                <ul class="sitemapleft">
                <li><strong>Analysis</strong></li>
                <li><a href="/page2A.html">View of the Climate By Weather Station</a></li>
                <li><a href="/page2B.html">View of the Climate By Climate Metric</a></li>
                <li><a href="/page3A.html">Similarities in Weather Stations</a></li>
                <li><a href="/page3B.html">Similarities in Climate Metrics</a></li>
                <li><a href="/page3C.html">Impact on one Metric from another Metric</a></li>
                </ul>
                <ul class="sitemapright">
                <li><strong>Page</strong></li>
                <li><a href="/">Home Page</a></li>
                <li><a href="/mission.html">Mission Statement</a></li>
                <li><a href="/mission.html#help">How to Use</a></li>
                <li><a href="/equipment.html">Dataset Overview</a></li>
                <li><a href="/page2C.html">Threats to Climate Data Quality</a></li>
                </ul>              
            </div>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }


        public ArrayList<THREEB> outputPeriod1(String location, String startDate, String endDate) {
        ArrayList<THREEB> period1 = new ArrayList<THREEB>();

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                SELECT  
                    avg(mintemp) AS avgMinTemp,
                    avg(maxtemp) AS avgMaxTemp,
                    sum(precipitation) AS precipitation,
                    sum(evaporation) AS evaporation,
                    avg(humidity) AS humidity,
                    avg(sunshine) AS sunshine,
                    avg(okta) AS okta
                    FROM observation """
                + " WHERE location = '" + location + "' " +
                    "AND dmy BETWEEN '" + startDate + "' AND '" + endDate + "';";

            ResultSet results = statement.executeQuery(query);

            if (results.next()) {
            String avgMinTemp = results.getString("avgMinTemp");
            String avgMaxTemp = results.getString("avgMaxTemp");
            String precipitation = results.getString("precipitation");
            String evaporation = results.getString("evaporation");
            String humidity = results.getString("humidity");
            String sunshine = results.getString("sunshine");
            String okta = results.getString("okta");

            if (okta == null) okta = "0";
            if (avgMinTemp == null) avgMinTemp = "0";
            if (avgMaxTemp == null) avgMaxTemp = "0";
            if (precipitation == null) precipitation = "0";
            if (evaporation == null) evaporation = "0";
            if (humidity == null) humidity = "0";
            if (sunshine == null) sunshine = "0";

            THREEB period1OBJ = new THREEB(avgMinTemp, avgMaxTemp, precipitation, evaporation, humidity, sunshine, okta);
            period1.add(period1OBJ);
            }
            

            
           
            // Close the statement because we are done with it1
                statement.close();
            } catch (SQLException e) {
                // If there is an error, lets just pring the error
                System.err.println(e.getMessage());
            } finally {
                // Safety code to cleanup
                try {
                    if (connection != null) {
                    connection.close();
                }
                } catch (SQLException e) {
                    // connection close failed.
                    System.err.println(e.getMessage());
                }
            }   
            return period1;                  
    }


            public ArrayList<THREEB> outputPeriod2(String location, String startDate, String endDate) {
        ArrayList<THREEB> period2 = new ArrayList<THREEB>();

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = """
                SELECT  
                    avg(mintemp) AS avgMinTemp,
                    avg(maxtemp) AS avgMaxTemp,
                    sum(precipitation) AS precipitation,
                    sum(evaporation) AS evaporation,
                    avg(humidity) AS humidity,
                    avg(sunshine) AS sunshine,      
                    avg(okta) AS okta
                    FROM observation """
                + " WHERE location = '" + location + "' " +
                    "AND dmy BETWEEN '" + startDate + "' AND '" + endDate + "';";

            ResultSet results = statement.executeQuery(query);

            if (results.next()) {
            String avgMinTemp = results.getString("avgMinTemp");
            String avgMaxTemp = results.getString("avgMaxTemp");
            String precipitation = results.getString("precipitation");
            String evaporation = results.getString("evaporation");
            String humidity = results.getString("humidity");
            String sunshine = results.getString("sunshine");
            String okta = results.getString("okta");

            if (okta == null) okta = "0";
            if (avgMinTemp == null) avgMinTemp = "0";
            if (avgMaxTemp == null) avgMaxTemp = "0";
            if (precipitation == null) precipitation = "0";
            if (evaporation == null) evaporation = "0";
            if (humidity == null) humidity = "0";
            if (sunshine == null) sunshine = "0";


            THREEB period2OBJ = new THREEB(avgMinTemp, avgMaxTemp, precipitation, evaporation, humidity, sunshine, okta);
            period2.add(period2OBJ);
            }

            
           
            // Close the statement because we are done with it1
                statement.close();
            } catch (SQLException e) {
                // If there is an error, lets just pring the error
                System.err.println(e.getMessage());
            } finally {
                // Safety code to cleanup
                try {
                    if (connection != null) {
                    connection.close();
                }
                } catch (SQLException e) {
                    // connection close failed.
                    System.err.println(e.getMessage());
                }
            }   
            return period2;                  
    }

        public String locations(){
        String html = "<option value=''>Select One</option>";

        Connection connection = null;

        try{
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT DISTINCT location FROM observation ORDER BY location ASC; ";

            ResultSet results = statement.executeQuery(query);

            while(results.next()) { 
                String location = results.getString("location");
                // Add a row to the HTML table
                html = html + "<option value='" + location + "'>" + location + "</option>";
            }

        // Close the statement because we are done with it
                statement.close();
            } catch (SQLException e) {
                // If there is an error, lets just pring the error
                System.err.println(e.getMessage());
            } finally {
                // Safety code to cleanup
                try {
                    if (connection != null) {
                    connection.close();
                }
                } catch (SQLException e) {
                    // connection close failed.
                    System.err.println(e.getMessage());
                }
        }
        return html;
    }



        private void addComparison(List<MetricComparison> comparisons, String metric, double change, String referenceMetric) {
    if (metric.equals(referenceMetric)) {
        return; 
    }
    comparisons.add(new MetricComparison(metric, Math.abs(change)));
}

private String tableRowForMetric(MetricComparison mc, THREEB period1, THREEB period2, ChangeResult changes) {
    String htmlRow = "";
    String metric = mc.getMetric();
    switch (metric) {
        case "AvgMinTemp":
            htmlRow = "<tr><td>Average Min Temp</td><td>" + period1.getAvgMinTemp() + "(°c)</td><td>" + period2.getAvgMinTemp() + "</td><td>" + changes.getPercentageChangeAvgMinTemp() + "%</td></tr>";
            break;
        case "AvgMaxTemp":
            htmlRow = "<tr><td>Average Max Temp</td><td>" + period1.getAvgMaxTemp() + "(°c)</td><td>" + period2.getAvgMaxTemp() + "</td><td>" + changes.getPercentageChangeAvgMaxTemp() + "%</td></tr>";
            break;
        case "Precipitation":
            htmlRow = "<tr><td>Precipitation</td><td>" + period1.getPrecipitation() + "(mm)</td><td>" + period2.getPrecipitation() + "</td><td>" + changes.getPercentageChangePrecipitation() + "%</td></tr>";
            break;
        case "Evaporation":
            htmlRow = "<tr><td>Evaporation</td><td>" + period1.getEvaporation() + "(mm)</td><td>" + period2.getEvaporation() + "</td><td>" + changes.getPercentageChangeEvaporation() + "%</td></tr>";
            break;
        case "Humidity":
            htmlRow = "<tr><td>Humidity</td><td>" + period1.getHumidity() + "(%)</td><td>" + period2.getHumidity() + "</td><td>" + changes.getPercentageChangeHumidity() + "%</td></tr>";
            break;
        case "Sunshine":
            htmlRow = "<tr><td>Sunshine</td><td>" + period1.getSunshine() + "(hrs)</td><td>" + period2.getSunshine() + "</td><td>" + changes.getPercentageChangeSunshine() + "%</td></tr>";
            break;
        case "Okta":
            htmlRow = "<tr><td>Cloud Coverage</td><td>" + period1.getOkta() + "(okta)</td><td>" + period2.getOkta() + "</td><td>" + changes.getPercentageChangeOkta() + "%</td></tr>";
            break;
    }
    return htmlRow;

    }
    private class MetricComparison {
    private String metric;
    private double difference;

    public MetricComparison(String metric, double difference) {
        this.metric = metric;
        this.difference = difference;
    }

    public String getMetric() {
        return metric;
    }

    public double getDifference() {
        return difference;
    }
}
}
