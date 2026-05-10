package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

       
        html = html + "<head>"
               + "<meta charset=\"UTF-8\">"
               + "<title>Focused View by Station</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        //Get the dropdown icon for topnav
        html = html + "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>";
        html = html + "<link rel='stylesheet' type='text/css' href='STB.css' />";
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
                    <li>Climate By Weather Station</li>
                </ul>
                <h1>Focused View by Weather Station</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Info Topbar
        html = html + """
                <div class='topbar'>
                <h3>Overview</h3>
                <p>Use the filters on the left to view the most recent climate observations from weather stations across Australia.<br>
                Filter by state, latitude range and cliamte metric.<br>
                <br<br><br>
                The resulting table displays the average values of the selected <strong>climate metric</strong> and the <strong>quailty flag</strong> of the data.<br>
                Only the latest avaliable per weather station is shown.
                </p>
                </div>
                <hr>
            """;


        // Filter Sidebar
        html = html + """
                <div class="row">
                <div class='sidebar'>
                <form method = 'get' action='/page2A.html'>
                    <h3>Filter</h3>
                    <label>State<span class='tooltip'>?
                        <span class='tooltiptext'>Select one state or territory to filter weather stations</span>
                    </span></label>
                    <br>
                    <select name='state' required>
                        <option value=''>Select One</option>
                        <option value='N.S.W.'>New South Wales</option>
                        <option value='VIC'>Victoria</option>
                        <option value='QLD'>Queensland</option>
                        <option value='S.A.'>South Australia</option>
                        <option value='W.A.'>Western Australia</option>
                        <option value='TAS'>Tasmania</option>
                        <option value='N.T.'>Northern Territory</option>
                        <option value='A.A.T.'>Australian Antartic Territory</option>
                         <option value='A.E.T.'>Australian External Territories</option>
                    </select>
                    <br>
                    <label>Start Latitude<span class='tooltip'>?
                        <span class='tooltiptext'>Enter a numeric latitude value between -68.5744 and -11.4021</span>
                    </span></label>
                    <br>
                    <input type='number' name='start_latitude' style='width: 100px;' max='-11.4021' min='-68.5744' step='0.0001' placeholder='-11.4021' required>
                    <br>
                    <label>End Latitude<span class='tooltip'>?
                        <span class='tooltiptext'>Enter a numeric latitude value between -68.5744 and -11.4021</span>
                    </span></label>
                    <br>
                    <input type='number' name='end_latitude' style='width: 100px;' max='-11.4021' min='-68.5744' step='0.0001' placeholder='-68.5744' required>
                    <br>
                    <label>Climate Metric <span class='tooltip'>?
                        <span class='tooltiptext'>Select the type of climate data to view</span>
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

        // Filter Inputs (get query pramameter from url as input)
        String state = context.queryParam("state");
        String startLat = context.queryParam("start_latitude");
        String endLat = context.queryParam("end_latitude");
        String metric = context.queryParam("metric");

        System.out.println("User Inputs from URL:");
        System.out.println("State: " + state);
        System.out.println("Start Latitude: " + startLat);
        System.out.println("End Latitude: " + endLat);
        System.out.println("Metric: " + metric);

        //checks for null or empty values
        if (state != null && !state.isEmpty() 
        && startLat != null && !startLat.isEmpty()
        && endLat != null && !endLat.isEmpty()
        && metric != null && !metric.isEmpty()) {
            try {
                ArrayList<ClimateData> data = getClimateData(state, Double.parseDouble(startLat), Double.parseDouble(endLat), metric);
                System.out.println("Rows returned: " + data.size());
                if (data.isEmpty()) {
                    html += "<p>No matching records found. Please check your filter criteria.</p>";
                }

                html = html + "<div class=mainboxfill>";
                html = html + "<h3> Weather Stations in " + state + "</h3>"
                + "<p>Only the latest valid entry for each weather station is displayed</p>"
                + "<p><strong>Click on any column header to sort the table by that column. Click again to reverse the order.</strong></p>";
                //columm header
                html = html + "<table style='width: 100%;' id='table'>";
                html = html + "<tr><th onclick='sortCol(0)'>Site</th><th onclick='sortCol(1)'>Date</th><th onclick='sortCol(2)'>Name</th><th onclick='sortCol(3)'>Region</th><th onclick='sortCol(4)'>Latitude</th>";
                
                switch (metric.toLowerCase()) {
                    case "temp":
                    html = html + "<th onclick='sortCol(5)'>Max Temp</th><th onclick='sortCol(6)'>Max Quality</th><th onclick='sortCol(7)'>Max Temp</th><th onclick='sortCol(8)'>Max Quality</th>";
                        break;
                    case "humidity":
                    html = html + "<th onclick='sortCol(5)'>Humidity</th><th onclick='sortCol(6)'>Quality</th>";
                        break;
                    case "rainfall":
                    html = html + "<th onclick='sortCol(5)'>Precipitation</th><th onclick='sortCol(6)'>Quality</th><th onclick='sortCol(7)'>Rain Days</th>";
                        break;
                }

                html = html + "</tr>";

                //data rows
                for (ClimateData i:data) {
                    html = html + "<tr>";
                    html = html + "<td>" + i.getSite() + "</td>";
                    html = html + "<td>" + i.getDMY() + "</td>";
                    html = html + "<td>" + i.getName() + "</td>";
                    html = html + "<td>" + i.getRegion() + "</td>";
                    html = html + "<td>" + String.format("%.4f", i.getLat()) + "</td>";
                    if (metric.equalsIgnoreCase("temp")) {
                        html = html + "<td>" + i.getMaxTemp() + "°C</td>";
                        html = html + "<td>" + i.getMaxQuality() + "</td>";
                        html = html + "<td>" + i.getMinTemp() + "°C</td>";
                        html = html + "<td>" + i.getMinQuality() + "</td>";
                    }
                    else {
                        html = html + "<td>" + i.getMetric() + "</td>";
                        html = html + "<td>" + i.getQuality() + "</td>";
                    }
                    if (metric.equalsIgnoreCase("rainfall")) {
                        html = html + "<td>" + i.getRainDays() + "</td>";
                    }
                    html = html + "</tr>";
                }
                html = html + "</table>";
                html = html + "</div>";
            }
            catch (NumberFormatException e) {
                html = html + "<p>invalid latitued vaules</p>";

            }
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

public ArrayList<ClimateData> getClimateData(String state, double startLat, double endLat, String metric) {

    
    ArrayList<ClimateData> data = new ArrayList<>();
    
    Connection connection = null;

    try {
            // Connect to JDBC data base

            System.out.println("=== Filter Inputs ===");
            System.out.println("State: " + state);
            System.out.println("Start Latitude: " + startLat);
            System.out.println("End Latitude: " + endLat);
            System.out.println("Metric: " + metric);

            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // The Query
            String query = "";

            //adding metric to query
            // adding subquery to filter through all records to only show the latest entry by the weather station
            switch(metric.toLowerCase()) {
                case "temp":
                query = """
                        SELECT loc.site, loc.name, loc.lat, loc.region, loc.state, ob.location,
                        ob.dmy, ob.MaxTemp, ob.MaxTempQual, ob.MinTemp, ob.MinTempQual
                        FROM Location loc
                        JOIN (
                            SELECT location, MAX(dmy) AS latest_dmy
                            FROM observation
                            GROUP BY location
                        ) latest ON loc.site = latest.location
                        JOIN observation ob ON ob.location = latest.location AND ob.dmy = latest.latest_dmy
                        WHERE loc.state = ? AND loc.lat BETWEEN ? AND ?
                        AND ob.MaxTemp IS NOT NULL AND ob.MinTemp IS NOT NULL
                        AND TRIM(ob.MaxTemp) != '' AND TRIM(ob.MinTemp) != ''
                        """;
                    break;
                case "humidity":
                query = """
                        SELECT loc.site, loc.name, loc.lat, loc.region, loc.state,
                        ob.location, ob.dmy, 
                        ob.Humidity, ob.HumidityQual
                        FROM Location loc
                        JOIN (
                            SELECT location, MAX(dmy) AS latest_dmy
                            FROM observation
                            GROUP BY location
                        ) latest ON loc.site = latest.location
                        JOIN observation ob ON ob.location = latest.location AND ob.dmy = latest.latest_dmy
                        WHERE loc.state = ? AND loc.lat BETWEEN ? AND ?
                        AND ob.Humidity IS NOT NULL AND ob.HumidityQual IS NOT NULL
                        AND TRIM(ob.Humidity) != '' AND TRIM(ob.HumidityQual) != ''
                        """;
                    break;
                case "rainfall":
                query = """
                        SELECT 
                            loc.site, loc.name, loc.lat, loc.region, loc.state, 
                            ob.location,ob.dmy, 
                            ob.Precipitation, ob.PrecipQual, ob.RainDaysNum
                        FROM Location loc
                        JOIN (
                            SELECT location, MAX(dmy) AS latest_dmy
                            FROM observation
                            WHERE Precipitation IS NOT NULL AND PrecipQual IS NOT NULL AND RainDaysNum IS NOT NULL
                            AND TRIM(Precipitation) != '' AND TRIM(PrecipQual) != '' AND TRIM(RainDaysNum) != ''
                            GROUP BY location
                        ) latest ON loc.site = latest.location
                        JOIN observation ob 
                            ON ob.location = latest.location 
                            AND ob.dmy = latest.latest_dmy
                        WHERE loc.state = ?
                        AND loc.lat BETWEEN ? AND ?;
                        """;
                    break;
            }

            System.out.println("=== SQL Query ===");
            System.out.println(query);

            //placeholders values
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, state);
            statement.setDouble(2, Math.max(startLat, endLat));
            statement.setDouble(3, Math.min(startLat, endLat));

            // Get Result
            ResultSet results = statement.executeQuery();

            // Process all of the results
            // The "results" variable is similar to an array
            // We can iterate through all of the database query results
            while (results.next()) {
                switch (metric.toLowerCase()) {
                    case "temp":
                        data.add(new ClimateData(
                            results.getString("site"),
                            results.getString("name"),
                            results.getDouble("lat"),
                            results.getString("state"),
                            results.getString("region"),
                            results.getString("location"),
                            results.getString("dmy"),
                            results.getString("MaxTemp"),
                            results.getString("MinTemp"),
                            results.getString("MaxTempQual"),
                            results.getString("MinTempQual")
                        ));
                        break;
                    case "humidity":
                        data.add(new ClimateData(
                            results.getString("site"),
                            results.getString("name"),
                            results.getDouble("lat"),
                            results.getString("state"),
                            results.getString("region"),
                            results.getString("location"),
                            results.getString("dmy"),
                            String.format("%.1f", results.getDouble("Humidity")),
                            results.getString("HumidityQual")
                        ));
                        break;
                    case "rainfall":
                        data.add(new ClimateData(
                            results.getString("site"),
                            results.getString("name"),
                            results.getDouble("lat"),
                            results.getString("state"),
                            results.getString("region"),
                            results.getString("location"),
                            results.getString("dmy"),
                            results.getString("Precipitation"),
                            results.getString("PrecipQual"),
                            results.getInt("RainDaysNum")
                        ));
                        break;                
                }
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
        return data;

    }
}