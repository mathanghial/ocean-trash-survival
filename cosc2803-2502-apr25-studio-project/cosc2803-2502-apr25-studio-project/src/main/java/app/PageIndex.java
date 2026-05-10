package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//Subtask A - Level 1 - Nidhi

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @editor David Eccles, 2025. email: david.eccles@rmit.edu.au
 */
public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Header information
        html = html + "<head>"
               + "<meta charset=\"UTF-8\">"
               + "<title>Homepage</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='stylesheet' type='text/css' href='index.css' />";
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

        // Header image
        html = html + "<img class='headerimg' src='LPheader.webp' alt='header image'/>";

        // Header title
         html = html + "<div class='container'>";
         html = html + "<h2>Your Guide to Australia's Climate Story </h2>";
         html = html + "<hr>";

        // Explore Content
        html = html + """
                <div class='sectiontitle'>Explore</div>
                <div class='exploregrid'>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="LPexplore1.jpg" alt="Data image"/>
                    <div class='explorelabel'>Data</div>
                    <a href="/pageData.html" class='lmbutton'>Learn More</a>
                    </div>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="LPexplore2.webp" alt="Similarities image"/>
                    <div class='explorelabel'>Similarities</div>
                    <a href="/pageSimilarties.html" class='lmbutton'>Learn More</a>
                    </div>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="LPexplore3.webp" alt="Focused View image"/>
                    <div class='explorelabel'>Focused View</div>
                    <a href="/pageFocusedView.html" class='lmbutton'>Learn More</a>
                    </div>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="LPexplore4.webp" alt="Mission image"/>
                    <div class='explorelabel'>Our Mission</div>
                    <a href="/mission.html" class='lmbutton'>Learn More</a>
                    </div>
                </div>
                <hr>
                """;

        html = html + """
                <div class='sectiontitle'>Data Snapshot</div>
                <div class='datagrid'>
                <div class='datacard'>
                <div class='datelabel'>Data Available From</div>
                <div class='datavalue'>🗓️ 1970 - 2020</div>
                <br>
                <div class='datavalue' style='font-size:9px'>Data from: Bureau of Meteorology</div>
                </div>
                <div class='datacard'>
                <div class='datelabel'>Lowest Temperature</div>
                <div class='datavalue' style='font-weight:500;'>🌡️ -47.3°C</div>
                <br>
                <div class='datavalue' style='font-size:9px'>Recorded by: TRANGIE RESEARCH STATION AWS, NSW 
                <br>Recorded on: 03-01-2011 </div>
                </div>
                <div class='datacard'>
                <div class='datelabel'>Highest Rainfall</div>
                <div class='datavalue' style='font-weight:500;'>🌧️ 99.8 mm<br></div>
                <br>
                <div class='datavalue' style='font-size:9px'>Latestly Recorded by: CAPE MORETON LIGHTHOUSE, QLD
                <br> Recorded on: 18-01-2020</div> </div>
                </div>
                <hr>
                """;

        // Finish the List HTML
        html = html + "</ul>";

        // Close Content div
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

    /**
     * Get the flags and their descriptors from the database.
     */
    public ArrayList<String> getFlags() {
        // Create the ArrayList of FLAG objects to return
        ArrayList<String> flags = new ArrayList<String>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM FlagQuality";
            
            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                String flag  = results.getString("flag");

                // Add the flag object to the array
                flags.add(flag);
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

        // Finally we return all of the flags
        return flags;
    }
}
