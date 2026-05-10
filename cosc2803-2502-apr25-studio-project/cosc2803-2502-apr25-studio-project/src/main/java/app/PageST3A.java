package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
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
public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>"
                + "<meta charset=\"UTF-8\">"
                + "<title>Similarities in Weather Stations</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='stylesheet' type='text/css' href='STB.css' />";
        //Get the dropdown icon for topnav
        html = html + "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>";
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
                    <li><a href='/pageSimilarties.html'>Similarties</a></li>
                    <li>Climate By Weather Station</li>
                </ul>
                <h1>Similarities in Weather Stations</h1>
            </div>
        """;

        // Info Topbar
        html = html + """
                <div class='topbar'>
                <h3>Overview</h3>
                <p>Use the filters on the left to compare similar weather stations are to a selected reference station.<br>
                Filter by a refrence station, time period (year range, date range or decade), number of similar weather stations to show and climate metric to compare.<br>
                <br><br>
                The resulting table will present the <strong>average metric</strong> for each station in the <strong>specified time period,</strong> the <strong>percentage change</strong> and the <strong>raw difference</strong>.<br>
                Results are sorted by similarity, with the most similar appearing below the reference station. 
                </p>
                </div>
                <hr>
            """;
        // The resulting table will present the <strong>average metric</strong> for each station in the <strong>specified time period,</strong> the <strong>percentage change</strong> (how much the station's average differs from the reference station in a percentage) and the <strong>raw difference</strong> (between the station and and the reference station). <br>

        //this is for the refrence weather stations to be used in the dropdown
        ArrayList<String> stations = new ArrayList<>();
        try{
            Connection connection = DriverManager.getConnection(JDBCConnection.DATABASE);
            Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery("SELECT name FROM Location ORDER BY name ASC");
                while (results.next()) {
                    stations.add(results.getString("name"));
                }
             } catch (SQLException e) {
                System.err.println(e.getMessage());
             }
        
        // Filter Sidebar
        html = html + "<div class='row'>"
                    + "<div class='sidebar'>"
                    + "<form method = 'get' action='/page3A.html'>" 
                    + "<h3>Filter</h3>";

        html = html + """
                    <label>Reference Weather Station<span class='tooltip'>?
                        <span class='tooltiptext'>Select a station to compare other stations against.
                    </span></label>
                    <br>
                    <select name='Weather_Station' required>
                        <option value=''>Select One</option>
                """;
        //adds all the stations into the dropdown
        for (String i:stations) {
            html = html + "<option value='" + i + "'>" + i + "</option>";
        }
        html = html + "</select><br>";
        html = html + """
                    <label>Time Period<span class='tooltip'>?
                        <span class='tooltiptext'>Choose only one time filter: year range, date range or decade.
                    </span></label>
                    <br><br>
                    <label>Year Range<span class='tooltip'>?
                        <span class='tooltiptext'>Select a starting and ending year (e.g. 1970 to 2020)</span>
                    </span></label>
                    <br>
                    <input type='number' name='start_year' style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    TO
                    <input type='number' name='end_year' style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    <br>
                    OR<br><br>
                    <label>Date Range<span class='tooltip'>?
                        <span class='tooltiptext'>Select a start and end date (e.g. 01-01-1970 to 31-12-2020)
                    </span></label>
                    <br>
                    <input type='date' name='start_date' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    TO
                    <input type='date' name='end_date' style='width: 100px;' min='1970-01-01' max='2020-12-31'>
                    <br>
                    OR <br><br>
                    <label>Decade<span class='tooltip'>?
                        <span class='tooltiptext'>Enter a start year of a decade (e.g. 1970 represents 1970 to 1979)
                    </span></label>
                    <br>
                     <input type='number' name='decade'  style='width: 100px;' min='1970' max='2020' placeholder='YYYY'>
                    <br>
                    <label>Number of Similar Weather Station<span class='tooltip'>?
                        <span class='tooltiptext'>Enter a how many similar stations you want to view (must be a postive number ≥ 1).
                    </span></label>
                    <br>
                    <input type='number' name='num_WeatherStation'  min='1' placeholder='Value' required>
                    <br>
                    <label>Climate Metric <span class='tooltip'>?
                        <span class='tooltiptext'>Select the type of climate data to view
                    </span></label><br>
                    <select name='metric' required>
                        <option value=''>Select One</option>
                        <option value='humidity'>Humidity</option>
                        <option value='rainfall'>Precipitation</option>
                        <option value='temp'>Temperature</option>
                    </select>

                    <br><br>
                    <button type='submit' class='apply'>Apply</button>
                    <button type='reset' class='reset'>Reset</button>
                    </form>
                </div>
            """;

        //Filter Inputs (get query pramameter from url as input)
        String refStations = context.queryParam("Weather_Station");
        String startYear = context.queryParam("start_year");
        String endYear = context.queryParam("end_year");
        String startDate = context.queryParam("start_date");
        String endDate = context.queryParam("end_date");
        String decade = context.queryParam("decade");
        String numWaetherStation = context.queryParam("num_WeatherStation");
        String metric = context.queryParam("metric");

        int num = 0;

        try {
            if (numWaetherStation != null && !numWaetherStation.isEmpty()) {
                //makes it an int to be able to use
                num = Integer.parseInt(numWaetherStation); 
            }
        }
        catch (NumberFormatException ignored) {
        }

        //used to check if only one time period is filed
        int used = 0; 
        String dateval = "";

        if (startYear != null && !startYear.isEmpty() && endYear != null && !endYear.isEmpty()) {
            used += 1;
            dateval = "(" + startYear + " - " + endYear + ")";
        }
        if (startDate != null && !startDate.isEmpty() && endDate != null && !endDate.isEmpty()) {
            used += 1;
            dateval = "(" + startDate + " - " + endDate + ")";
        }
        if (decade != null && !decade.isEmpty()) {
            used += 1;
            dateval = "(" + decade + " - " + (decade + 9) + ")";
        }

        //table only will be made if there 1 time period
        if (refStations != null && metric != null && used == 1) {
        
            ArrayList<StationComparison> data = getComparison(refStations, startYear, endYear, startDate, endDate, decade, num, metric);
            if (data.isEmpty()) {
                html = html + "<p>No results found. Please check your filters.</p>";
            }         
            html = html + "<div class=mainboxfill>";
            html = html +  "<h3>Comparison of Weather Stations Relative to " + refStations + "</h3>"
            + "<p><strong>Click on any column header to sort the table by that column. Click again to reverse the order.</strong></p>";
            html = html + "<table id='table'>";
            String metricCap = metric.substring(0,1).toUpperCase() + metric.substring(1);
            html = html + "<tr><th onclick='sortCol(0)'>Station</th><th onclick='sortCol(1)'> Avg " + metricCap + " in " + dateval + "</th><th onclick='sortCol(2)'>%Changed</th><th onclick='sortCol(3)'>Difference from " + refStations + "</th></tr>";

            //gets the data for list and makes rows
            for (StationComparison i : data) {
                if (metric.equalsIgnoreCase("temp")) {
                    html = html + "<tr><td>" + i.getName() + "</td>";
                    html = html + "<td>" + String.format("%.2f", i.getAverage()) + "°C</td>";
                    html = html + "<td>" + String.format("%.2f", i.getChange()) + "%</td>";
                    html = html + "<td>" + String.format("%.2f", i.getDifference()) + "°C</td></tr>";
                }
                if (metric.equalsIgnoreCase("humidity")) {
                    html = html + "<tr><td>" + i.getName() + "</td>";
                    html = html + "<td>" + String.format("%.2f", i.getAverage()) + "%</td>";
                    html = html + "<td>" + String.format("%.2f", i.getChange()) + "%</td>";
                    html = html + "<td>" + String.format("%.2f", i.getDifference()) + "%</td></tr>";
                }
                if (metric.equalsIgnoreCase("rainfall")) {
                    html = html + "<tr><td>" + i.getName() + "</td>";
                    html = html + "<td>" + String.format("%.2f", i.getAverage()) + " mm</td>";
                    html = html + "<td>" + String.format("%.2f", i.getChange()) + "%</td>";
                    html = html + "<td>" + String.format("%.2f", i.getDifference()) + " mm</td></tr>";
                }
            }
            html = html + "</table>";
            html = html + "</div>";
        }
        else if (used > 1) {

            html = html + "<p style='color:red; font-weight:600;'>Please enter only one time period filter.</p>";
        }
        else {
            html = html + "<h3>Please apply filters to view results!</h3>";
        }
        html = html + "</div>";

        html = html + """
            <script>
                function sortCol(n) {
                    var tables, rows, switching, i, x, y, shouldSwitch, dir, switchcount = 0;
                    table = document.getElementById("table");
                    switching = true;
                    dir = "asc";

                    while (switching) {
                        switching = false;
                        rows = table.rows;

                        for (i=1; i < (rows.length - 1); i++) {
                            shouldSwitch = false;
                            x = rows[i].getElementsByTagName("TD")[n];
                            y = rows[i+1].getElementsByTagName("TD")[n];

                            var xVal = x.innerHTML.trim();
                            var yVal = y.innerHTML.trim();

                            var xNum = parseFloat(xVal.replace(/[^0-9.\\-]/g, ""));
                            var yNum = parseFloat(yVal.replace(/[^0-9.\\-]/g, ""));

                            if (!isNaN(xNum) && !isNaN(yNum)) {
                                if ((dir === "asc" && xNum > yNum) || (dir === "desc" && xNum < yNum)) {
                                    shouldSwitch = true;
                                    break;
                                }                                

                            }
                            else {
                                if ((dir === "asc" && xVal.toLowerCase() > yVal.toLowerCase()) || (dir === "desc" && xVal.toLowerCase() < yVal.toLowerCase())) {
                                    shouldSwitch = true;
                                    break;
                                }                                                  
                            }
                        }

                        if (shouldSwitch) {
                            rows[i].parentNode.insertBefore(rows[i+1], rows[i]);
                            switching = true;
                            switchcount ++;
                        }
                        else {
                            if (switchcount === 0 && dir === "asc") {
                            dir = "desc";
                            switching = true;
                            }
                        }
                    }
                }
            </script>
                """;
        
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

    public ArrayList<StationComparison> getComparison(String refStation, String startYear, String endYear,
    String startDate, String endDate, String decade, int numStations, String metric) {
        ArrayList<StationComparison> data = new ArrayList<>();

        // query

        String query = "";
        
        //each metric has query
        switch(metric.toLowerCase()) {
            case "temp":
                query +=  """
                    SELECT 
                        loc.name AS name,
                        AVG((CAST(ob.MaxTemp AS REAL) + CAST(ob.MinTemp AS REAL)) / 2.0) AS Avg
                    FROM observation ob
                    JOIN 
                        Location loc ON ob.location = loc.site 
                    WHERE 
                        ob.MaxTemp IS NOT NULL AND ob.MinTemp IS NOT NULL
                        AND TRIM(ob.MaxTemp) != '' AND TRIM(ob.MinTemp) != ''
                        """;
                break;
            case "humidity":
                query += """
                    SELECT 
                        loc.name AS name,
                        AVG(CAST(ob.Humidity AS REAL)) AS Avg 
                    FROM observation ob 
                    JOIN 
                        Location loc ON ob.location = loc.site 
                    WHERE 
                        ob.Humidity IS NOT NULL AND TRIM(ob.Humidity) != ''    
                        """;
                break;
            case "rainfall":
                query += """
                    SELECT 
                        loc.name AS name,
                        AVG(CAST(ob.Precipitation AS REAL)) AS Avg 
                    FROM observation ob
                    JOIN 
                        Location loc ON ob.location = loc.site 
                    WHERE 
                        ob.Precipitation IS NOT NULL AND TRIM(ob.Precipitation) != ''   
                        """;
                break;
        }

        //ensures that it's only using one date 
        if (startYear != null && !startYear.isEmpty() && endYear != null && !endYear.isEmpty()) {
            query += "AND substr(dmy, 1, 4) BETWEEN ? AND ? ";
        } 
        else if (startDate != null && !startDate.isEmpty() && endDate != null && !endDate.isEmpty()) {
            query += "AND ob.dmy BETWEEN ? AND ? ";
        } 
        else if (decade != null && !decade.isEmpty()) {
            query += "AND substr(dmy, 1, 4) BETWEEN ? AND ? ";
        }

        query += "GROUP BY loc.name";

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            PreparedStatement statement = connection.prepareStatement(query);

            //replaces plaeholders 
            if (query.contains("?")) {
                if (startYear != null && !startYear.isEmpty()) {
                    statement.setString(1, startYear);
                    statement.setString(2, endYear);
                }
                else if (startDate != null && !startDate.isEmpty()) {
                    statement.setString(1, startDate);
                    statement.setString(2, endDate);
                }
                else {
                    int decadeEnd = Integer.parseInt(decade) + 9;
                    statement.setString(1, decade);
                    statement.setString(2, String.valueOf(decadeEnd));
                }
            }

            
            ResultSet results = statement.executeQuery();


            ArrayList<StationComparison> comp = new ArrayList<>();

            StationComparison ref = null;
            double refval = 0;

            //returns SQL data and add to list, also idenitifes the ref
            while (results.next()) {
                String name = results.getString("name");
                double avg = results.getDouble("Avg");

                if (name.equalsIgnoreCase(refStation)) {
                    ref = new StationComparison(name, avg, 0, 0);
                    refval = avg;
                }
                else {
                    comp.add(new StationComparison(name, avg, 0, 0));   
                }
            }
            
            //compares avg val of the ref to the other stations
            if (ref != null) {
                for (StationComparison i:comp) {
                    // station avg  - ref avg
                    double diff = i.getAverage() - refval;
                    // (diff / ref avg) * 100
                    double chg = (refval !=0) ? (diff/refval) * 100 : 0;
                    i.setDifference(diff);
                    i.setChange(chg);
                }
            }
            
            // sorts how similar other weather stations are to ref
            comp.sort((a, b) -> Double.compare(Math.abs(a.getDifference()), Math.abs(b.getDifference())));

            //adds ref  weather stations as the first row
            
            data.add(ref);

            //rest of the data rows depening on num of weather stations
             for (int i = 0; i < Math.min(numStations, comp.size()); i++) {
                data.add(comp.get(i));
            }

            System.out.println("Final SQL: " + statement);
            System.out.println("Using refStation: " + refStation + ", metric: " + metric);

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
        return data;

    }

}
