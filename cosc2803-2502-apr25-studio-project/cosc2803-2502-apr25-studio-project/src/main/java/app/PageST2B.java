package app;

import java.util.ArrayList;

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

//Fletcher
//Subtask 2B

public class PageST2B implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2B.html";

    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Subtask 2.2</title>";

        //Add global CSS (external file)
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
                    <li><a href='/pageFocusedView.html'>Focused View</a></li>
                    <li>Climate By Climate Metric</li>
                </ul>
                <h1>Focused View on Climate by Climate Metric</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Info Topbar
        html = html + """
                <div class='topbar'>
                <p>Use the filters on the left to view focussed data on a specific climate metric within a certain range.<br>
                Filter by Date, Station Range and Climate Metric.<br>
                <br<br><br>
                The resulting table displays the values of the selected <strong>Climate Metric</strong> between the <strong>Dates</strong> selected.<br>
                </p>
                </div>
                <hr>
            """;


        // Filter Sidebar
        html = html + """
                <div class='row'>
                    <div class='sidebar'>
                        <form method = 'post' action='/page2B.html'>
                            <h3>Filter</h3>

                            <label for='metrictype_drop'>Climate Metric <span class='tooltip'>?
                                <span class='tooltiptext'>Choose the measurement to evaluate </span>
                            </span></label><br>
                            <select id='metrictype_drop' name='metrictype_drop' required>
                                <option value=''>Select One</option>
                                <option value='maxtemp'>Max Temp</option>
                                <option value='mintemp'>Min Temp</option>
                                <option value='precipitation'>Precipitation</option>
                                <option value='evaporation'>Evaporation</option>
                                <option value='humidity'>Humidity</option>
                                <option value='okta'>Cloud Cover</option>
                                <option value='sunshine'>Sunshine</option>
                            </select>
                            <br>""";
           

        html = html + """
                    <label for='stationRangeLower_set'>Station Range Lower<span class='tooltip'>?
                        <span class='tooltiptext'>Select the start of the station range</span>
                    </span></label>
                    <br>
                    <select id='stationRangeLower_set' name='stationRangeLower_set' required>""";
        html = html + locations(); // Call the locations method to get the options
        html = html + """
                    </select>
                    <br>""";

        html = html + """
                    <label for='stationRangeUpper_set'>Station Range Upper<span class='tooltip'>?
                        <span class='tooltiptext'>Select one state to filter by</span>
                    </span></label>
                    <br>
                    <select id='stationRangeUpper_set' name='stationRangeUpper_set' required>""";
        html = html + locations(); // Call the locations method to get the options
         
        html = html + """
                    </select>
                    <br>""";

        html = html + """
                    <label for='startDate_set'>Start Date <span class='tooltip'>?
                        <span class='tooltiptext'>Pick a starting date from 01/01/1970 - 31/12/2020</span>
                    </span></label><br>
                    <input type='date' name='startDate_set' min='1970-01-01' max='2020-12-31' required><br><br>
                    """;

        
        html = html + """
                    <label for='endDate_set'>End Date <span class='tooltip'>?
                        <span class='tooltiptext'>Pick an ending date from 01/01/1970 - 31/12/2020</span>
                    </span></label><br>
                    <input type='date' name='endDate_set' min='1970-01-01' max='2020-12-31' required><br><br>
                    """;


        html = html + """
                    <button type='submit' class='apply'>Apply</button>
                    <button type='reset' class='reset'>Reset</button>
                    </form>
                </div>
            """;

        String metrictype_drop = context.formParam("metrictype_drop");         
        String stationRangeLower_set = context.formParam("stationRangeLower_set");
        String stationRangeUpper_set = context.formParam("stationRangeUpper_set");
        String startDate_set = context.formParam("startDate_set");
        String endDate_set = context.formParam("endDate_set");

        String metricHeader = null;
        String metricUnit = null;
        if(metrictype_drop != null){
            if(metrictype_drop.equals("mintemp")){
                metricHeader = "Minimum Temperature";
                metricUnit = " (°c)";
            }else if(metrictype_drop.equals("maxtemp")){
                metricHeader = "Maximum Temperature";
                metricUnit = " (°c)"; 
            }else if(metrictype_drop.equals("precipitation")){
                metricHeader = "Precipitation";
                metricUnit = " (mm)";
            }else if(metrictype_drop.equals("evaporation")){
                metricHeader = "Evaporation";
                metricUnit = " (mm)";  
            }else if(metrictype_drop.equals("humidity")){
                metricHeader = "Humidity";
                metricUnit = " (%)";  
            }else if(metrictype_drop.equals("sunshine")){
                metricHeader = "Sunshine";
                metricUnit = " (hrs)";  
            }else if(metrictype_drop.equals("okta")){
                metricHeader = "Cloud Coverage";
                metricUnit = " (okta)";            
            }else{
                metricHeader = "error";
                metricUnit = null;
            }
        }

        html = html + "<div class='mainboxfill'>";

         if (metrictype_drop == null || stationRangeLower_set == null || stationRangeUpper_set == null || startDate_set == null || endDate_set == null) {
            html = html + "<h3>Please apply filters to view results!</h3>";
         }else{
            ArrayList<TWOBTABLE> data = outputData(metrictype_drop, stationRangeLower_set, stationRangeUpper_set, startDate_set, endDate_set);

            html = html + "<h3>View of " + metricHeader + " at selected Weather Stations</h3>" ;
            html = html + "<p>Valid Data for the select date range is shown</p>";

            html = html + "<table class='data-table'><tr><th>Location</th><th>Date</th><th>" + metricHeader + metricUnit + "</th></tr>";
            for (TWOBTABLE c : data) {
                html = html + "<tr><td>" + c.getStation() + "</td><td>" + c.getDate() + "</td><td>" + c.getMetric() + "</td></tr>";
            }


            html = html + "</table>";
        }
        if (metrictype_drop != null || stationRangeLower_set != null || stationRangeUpper_set != null || startDate_set != null || endDate_set != null) {
            ArrayList<TWOBSUMM> summary = outputSummary(metrictype_drop, stationRangeLower_set, stationRangeUpper_set, startDate_set, endDate_set);

            html = html + "<h3>Summary of Average " + metricHeader + "</h3>";
            html = html + "<table class='data-table'><tr><th>State</th><th>Average " + metricHeader + metricUnit + "</th></tr>";

            for (TWOBSUMM s : summary){
                html = html + "<tr><td>" + s.getState() + "</td><td>" + s.getMetric() + "</td></tr>";
            }
            html = html + "</table>";
        }

        html = html + "</div>";
        html = html + "</div>";       





        // Footer
        html = html + """
            <div class='footer'>
                <ul class='sitemapleft'>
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



     //Subtask 2B 

    public ArrayList<TWOBTABLE> outputData(String metrictype, String stationRangeLower, String stationRangeUpper, String startDate, String endDate) {
        ArrayList<TWOBTABLE> data = new ArrayList<TWOBTABLE>();

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // // The SQL Query to be executed 
            String query = "SELECT location, DMY, " + metrictype +
                                " FROM observation" +
                                " WHERE dmy >= " + "'" + startDate + "'" +
                                " AND dmy <= " + "'" + endDate + "'" +
                                " AND location >= " + stationRangeLower +
                                " AND location <= " + stationRangeUpper +
                                " AND TRIM(" + metrictype + ") != ''" +
                                " AND maxtemp IS NOT NULL;"; // modify this query to filter by metric type, date range, and station range. use joins\

            ResultSet results = statement.executeQuery(query);

            while(results.next()) {
                // Lookup the columns we need   
                String location = results.getString("location");
                String date = results.getString("dmy");
                String metricValue = results.getString(metrictype);

                TWOBTABLE twoBOBJ = new TWOBTABLE(location, date, metricValue);
                data.add(twoBOBJ);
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
            return data;                  
    }

        public ArrayList<TWOBSUMM> outputSummary(String metrictype, String stationRangeLower, String stationRangeUpper, String startDate, String endDate) {
        ArrayList<TWOBSUMM> summary = new ArrayList<TWOBSUMM>();

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // // The SQL Query to be executed 
            String query = "SELECT TRIM(UPPER(l.state)) AS state, " +
                        "ROUND(AVG(c." + metrictype + "), 2) AS Average " +
                        "FROM observation c " +
                        "INNER JOIN location l ON c.location = l.site " +
                        "WHERE c.DMY >= '" + startDate + "' " +
                        "AND c.DMY <= '" + endDate + "' " +
                        "AND c.location BETWEEN " + stationRangeLower + " AND " + stationRangeUpper + " " +
                        "AND TRIM(c." + metrictype + ") != '' " +
                        "AND c." + metrictype + " IS NOT NULL " +
                        "AND l.state IS NOT NULL " +
                        "AND TRIM(l.state) != '' " +
                        "GROUP BY TRIM(UPPER(l.state));";

            ResultSet results = statement.executeQuery(query);

            while(results.next()) {
                // Lookup the columns we need   
                String state = results.getString("state");
                String average = results.getString("average");

                TWOBSUMM twoBSummOBJ = new TWOBSUMM(state, average);
                summary.add(twoBSummOBJ);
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
            return summary;                  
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
}
