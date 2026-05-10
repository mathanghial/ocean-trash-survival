package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Subtask C - Level 1 - Mathanghi

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
    public class PageEquip implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/equipment.html";

    @Override
    public void handle(Context context) throws Exception {
        context.header("Content-Type", "text/html; charset=UTF-8");
        
       // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
       html = html + "<head>" +  
       "<meta charset='UTF-8'>" +  
       "<title>Climate Equipment</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='stylesheet' type='text/css' href='STB.css' />";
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
            <div class='header'>
              <ul class='breadcrumb'>
                    <li><a href='/'>Home</a></li>
                    <li><a href='/pageData.html'>Dataset</a></li>
                    <li>Data overview</li>
                </ul>
                <h1>Data Overview</h1>
            </div>
        """;
        

        // Add Div for page Content
        html = html + "<div class='content'>";

        html += """
       <div class='topbar'>
        <h2>Summary of the Dataset</h2>
        <p>This table highlights key attributes of the dataset, offering insight into the collected information, its significance, and how each element contributes to climate analysis</p>
       </div>
       <table border='1'>
       <tr>
            <th>Collection Name</th>
            <th>Attribute Name</th>
            <th>Natural Label</th>
            <th>Description</th>
        </tr>
""";
        
        

        DatabaseHelper dbHelper = new DatabaseHelper(); // Create an instance
        ArrayList<DatasetSummary> dataset = dbHelper.getDatasetSummary(); // Call the method

        if (dataset.isEmpty()) {
              html += "<tr><td colspan='4'>No data found.</td></tr>";
        } else {
            for (DatasetSummary row : dataset) {
                     html += "<tr>";
                     html += "<td>" + row.getCollectionName() + "</td>";
                     html += "<td>" + row.getAttributeName() + "</td>";
                     html += "<td>" + row.getNaturalLabel() + "</td>";
                     html += "<td>" + row.getDescription() + "</td>";
                     html += "</tr>";
            }
    }
        

        // Close table and Content 
       html += "</table></div>";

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
    


public class DatabaseHelper {

    // Helper method to fetch data from the metadata table
    public ArrayList<DatasetSummary> getDatasetSummary() {
        ArrayList<DatasetSummary> data = new ArrayList<>();
        Connection connection = null;

        try {
            // Connect to the SQLite database
            String databaseUrl = JDBCConnection.DATABASE; // Ensure this points to the correct climate.db
            System.out.println("Connecting to database: " + databaseUrl);
            connection = DriverManager.getConnection(databaseUrl);

            // Prepare an SQL query and set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // SQL Query to fetch dataset metadata
            String query = "SELECT collectionName, field AS attribute_name, naturalLabel, description FROM metadata ORDER BY field";
            System.out.println("Executing query: " + query);

            // Execute the query and fetch results
            ResultSet results = statement.executeQuery(query);
            boolean hasData = false;

            // Define the correct degree symbol
            String degreeSymbol = "\u00B0"; // Unicode for °

            // Process all results
            while (results.next()) {
                hasData = true;

                // Retrieve data from the database
                String collectionName = results.getString("collectionName");
                String attributeName = results.getString("attribute_name");
                String naturalLabel = results.getString("naturalLabel");
                String description = results.getString("description");

                // Debugging: Print raw data before replacing anything
                System.out.println("Raw Data (naturalLabel): " + naturalLabel);
                System.out.println("Raw Data (description): " + description);

                // Replace the unknown character (�) with the correct degree symbol (°)
                naturalLabel = naturalLabel.replace("\ufffd", degreeSymbol);

                // Create a new DatasetSummary object with corrected values
                DatasetSummary row = new DatasetSummary(collectionName, attributeName, naturalLabel, description);
                data.add(row);

                // Print retrieved data for debugging
                System.out.println("Updated Row: " + row);
            }

            // Debugging message if no data is found
            if (!hasData) {
                System.out.println("No data found in metadata table.");
            }

            // Close the statement
            statement.close();
        } catch (SQLException e) {
            // Print detailed SQL errors for debugging
            System.err.println("SQL error fetching data: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure the database connection is closed to prevent resource leaks
            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("Database connection closed.");
                }
            } catch (SQLException e) {
                System.err.println("Connection close error: " + e.getMessage());
            }
        }

        // Return the collected dataset summary
        return data;
    }
  }
}