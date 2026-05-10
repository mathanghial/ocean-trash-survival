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
public class PageSimilarites implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/pageSimilarties.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Header information
        html = html + "<head>" + 
               "<title>Homepage</title>";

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

        // Add header content block
        html = html + """
                <ul class='breadcrumb'>
                    <li><a href='/'>Home</a></li>
                    <li>Similarites</li>
                </ul>
        """;

        // Header title
         html = html + "<div class='container'>";
         html = html + "<h2>Similarities</h2>";
         html = html + "<hr>";

        // Explore Content
        html = html + """
                <div class='sectiontitle'>Discover</div>
                <div class='exploregrid'>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="sim1.webp" alt="stations image"/>
                    <div class='explorelabel'>Similarities in Weather Stations</div>
                    <a href="/page3A.html" class='lmbutton'>Learn More</a>
                    </div>
                    <div class='exploreitem'>
                    <img class="exploreimg" src="sim2.webp" alt="metric image"/>
                    <div class='explorelabel'>Similarities in Climate Metircs</div>
                    <a href="/page3B.html" class='lmbutton'>Learn More</a>
                </div>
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
