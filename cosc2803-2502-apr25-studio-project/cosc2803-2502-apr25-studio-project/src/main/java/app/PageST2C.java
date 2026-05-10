package app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map; 
import java.util.TreeMap;      


import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.time.LocalDate;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST2C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2C.html";

    @Override
    public void handle(Context context) throws Exception {
        // Get filter parameters from the query string
        String qualityFlag = context.queryParam("qualityFlag");
        String metric = context.queryParam("metric");

        if (qualityFlag != null) {
        qualityFlag = qualityFlag.trim().toUpperCase(); 
        List<String> validFlags = List.of("Y", "N", "W", "S", "I", "X");
        if (!validFlags.contains(qualityFlag)) {
            qualityFlag = null; 
        }
    }

    // Normalize metric (case-insensitive)
    if (metric != null) {
        metric = metric.trim().toLowerCase(); 
        Map<String, String> validMetrics = Map.of(
            "humidity", "humidity",
            "precipitation", "precipitation",
            "max_temp", "max_temp",
            "min_temp", "min_temp",
            "evaporation", "evaporation",
            "okta", "okta",
            "sunshine", "sunshine"
        );
        if (!validMetrics.containsKey(metric)) {
            metric = null; 
        }
    }
        
    String startDate = context.queryParam("startDate");
        String endDate = context.queryParam("endDate");
        String sortBy = context.queryParam("sortBy");
        String sortOrder = context.queryParam("sortOrder");

        //Pagination Setup
        int page = 1;
        String pageParam = context.queryParam("page");
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        int pageSize = 200; // page size defined
        int offset = (page - 1) * pageSize;

        // Set display labels for table header based on selected metric
       String metricDisplayName = " Climate Metric";
       String metricQualityLabel = "Metric Quality";

       if (metric != null) {
               switch (metric) {
                    case "humidity":
                         metricDisplayName = "Humidity";
                         metricQualityLabel = "Humidity Quality";
                         break;
                    case "Precipitation":
                         metricDisplayName = "Precipitation";
                         metricQualityLabel = "Precipitation Quality";
                         break;
                    case "max_temp":
                           metricDisplayName = "Max Temperature";
                           metricQualityLabel = "Max Temp Quality";
                           break;
                    case "min_temp":
                            metricDisplayName = "Min Temperature";
                            metricQualityLabel = "Min Temp Quality";
                            break;
                    case "Evaporation":
                         metricDisplayName = "Evaporation";
                         metricQualityLabel = "Evaporation Quality";
                         break;
                    case "Sunshine":
                           metricDisplayName = "Sunshine";
                           metricQualityLabel = "Sunshine Quality";
                           break;
                    case "Okta":
                            metricDisplayName = "Cloud Cover";
                            metricQualityLabel = "Cloud Cover Quality";
                            break;
                    default:
                            metricDisplayName = "Climate Metric";
                            metricQualityLabel = "Quality";
                    
    }
}

        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Threats to Climate data quality</title>";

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
                    <li><a href='/pageData.html'>Dataset</a></li>
                    <li>Threats to Data</li>
                </ul>
                <h1>Threats to Climate data quality</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

         // Info Topbar
        html += """
            <div class='topbar'>
                <p>This page provides insights into the quality of climate data collected across Australian stations. You can filter by data quality flags, metrics, and date range.</p>
            </div>
            <hr>
        """;
        
         // Filter Sidebar
        html += "<div class='row'>";
        html += "<div class='sidebar'>";
        html +="<form method='get' action='/page2C.html'>";
        html += "<h3>Filter</h3>";

                        // Quality Flag
                        html += "<label>Select Quality Flag <span class='tooltip'>?<span class='tooltiptext'>Choose a data quality flag to analyse </span></span></label><br>";
                        html += "<input list='qualityFlags' name='qualityFlag' required" + (qualityFlag != null ? " value='" + qualityFlag + "'" : "") + "><br>";
                        html += "<datalist id='qualityFlags'>";
                        html += "<option value='Y'>Y - Quality controlled and acceptable</option>";
                        html += "<option value='N'>N - Not quality controlled</option>";
                        html += "<option value='W'>W - Quality controlled and considered wrong</option>";
                        html += "<option value='S'>S - Quality controlled and considered suspect</option>";
                        html += "<option value='I'>I - Quality controlled and inconsistent with other known information</option>";
                        html += "<option value='X'>X - No quality information available</option>";
                        html += "</datalist>";

                        //Climate Metric
                        html += "<label>Select Climate Metric <span class='tooltip'>?<span class='tooltiptext'>Choose the measurement to evaluate </span></span></label><br>";
                        html += "<input list='climateMetrics' name='metric' required" + (metric != null ? " value='" + metric + "'" : "") + "><br>";
                        html += "<datalist id='climateMetrics'>";
                        html += "<option value='humidity'>Humidity</option>";
                        html += "<option value='precipitation'>Precipitation</option>";
                        html += "<option value='max_temp'>Max Temperature</option>";
                        html += "<option value='min_temp'>Min Temperature</option>";
                        html += "<option value='evaporation'>Evaporation</option>";
                        html += "<option value='okta'>Cloud Cover</option>";
                        html += "<option value='sunshine'>Sunshine</option>";
                        html += "</datalist>";


                        //Start Date
                        html += "<label>Start Date <span class='tooltip'>?<span class='tooltiptext'>Pick a starting date from 01/01/1970 - 31/12/2020 </span></span></label><br>";
                        html += "<input type='date' name='startDate' min='1970-01-01' max='2020-12-31' required" + (startDate != null ? " value='" + startDate + "'" : "") + "><br><br>";

                        //End Date
                        html += "<label>End Date <span class='tooltip'>?<span class='tooltiptext'>Pick an ending date from 01/01/1970 - 31/12/2020 </span></span></label><br>";
                        html += "<input type='date' name='endDate' min='1970-01-01' max='2020-12-31' required" + (endDate != null ? " value='" + endDate + "'" : "") + "><br><br>";
                         
                        // Sort By dropdown
                        html += "<label>Sort By <span class='tooltip'>?<span class='tooltiptext'>Choose the column to sort the results by.</span></span></label><br>";
                        html += "<select name='sortBy'>";
                        html += "<option value=''>Do Not Sort</option>";
                        html += "<option value='location'" + (sortBy != null && sortBy.equals("location") ? " selected" : "") + ">Station ID</option>";
                        html += "<option value='dmy'" + (sortBy != null && sortBy.equals("dmy") ? " selected" : "") + ">Date</option>";
                        html += "<option value='metricValue'" + (sortBy != null && sortBy.equals("metricValue") ? " selected" : "") + ">" + metricDisplayName + "</option>";
                        html += "<option value='qualityFlag'" + (sortBy != null && sortBy.equals("qualityFlag") ? " selected" : "") + ">" + metricQualityLabel + "</option>";
                        html += "</select><br><br>";

                        // Sort Order dropdown
                        html += "<label>Sort Order <span class='tooltip'>?<span class='tooltiptext'>Choose the order to sort the results (Ascending or Descending).</span></span></label><br>";
                        html += "<select name='sortOrder'>";
                        html += "<option value='ASC'" + (sortOrder != null && sortOrder.equals("ASC") ? " selected" : "") + ">Ascending</option>";
                        html += "<option value='DESC'" + (sortOrder != null && sortOrder.equals("DESC") ? " selected" : "") + ">Descending</option>";
                        html += "</select><br><br>";

                        //Buttons
                        html += "<button type='submit' class='apply'>Apply</button>";
                        html += "<a href='/page2C.html' class='reset'>Reset</a>";
                        html += "</form>";
                        html +="</div>";
      


         
        html += "<div class='mainbox'>";
        


       //If filters haven't been applied, show this message:
       if (qualityFlag == null || metric == null || startDate == null || endDate == null) {
                 html = html + "<h3>Please apply filters to view results!</h3>";
       } else {
            try {
                LocalDate start = LocalDate.parse(startDate); 
                LocalDate end = LocalDate.parse(endDate); 
                 if (start.isAfter(end)) { 
                    html += "<h3 class='error'>Error: Start date cannot be after End date. Please select a valid date range.</h3>";
                 } else {
                      html = html + "<h3>View of Climate quality  (" + qualityFlag + ") for " + metricDisplayName + "</h3>";
                      html = html + "<p>Valid Data for the select date range is shown</p>";
                      html += "<table>";
                      html += "<tr>";
                      html += "<th>Station ID</th>";
                      html += "<th>Date</th>";
                      html += "<th>" + metricDisplayName + "</th>";
                      html += "<th>" + metricQualityLabel + "</th>";
                      html += "</tr>";
                      //If filters are applied, fetch data
                      ArrayList<String[]> results = fetchClimateData(qualityFlag, metric, startDate, endDate, pageSize, offset, sortBy, sortOrder);
                      // Determine if there's a next page
                      boolean hasNextPage = results.size() > pageSize;

                     // Trim the results to actual page size before displaying
                     if (hasNextPage) {
                     results.remove(results.size() - 1); // Remove the extra record
                    }

                     //If no data found
                     if (results.isEmpty()) {
                            html += "<tr><td colspan='4'>No data found for selected filters.</td></tr>";
                     } else {
                           //Render table rows
                           for (String[] row : results) {
                                   html += "<tr>";
                                   for (String cell : row) {
                                           html += "<td>" + cell + "</td>";
                                    }
                                    html += "</tr>";
                            }
                   
                           //Pagination
                           html += "<tr><td colspan='4'>";
                           String baseUrl = "/page2C.html?qualityFlag=" + qualityFlag +
                                 "&metric=" + metric + "&startDate=" + startDate +
                                 "&endDate=" + endDate;

                            if (page > 1) {
                                html += "<a class='page-btn' href='" + baseUrl + "&page=" + (page - 1) + "'>Previous</a> ";
                            }
                            if (hasNextPage) {
                                  html += "<a class='page-btn' href='" + baseUrl + "&page=" + (page + 1) + "'>Next</a>";
                            }
                            html += "</td></tr>";
            }
            html += "</table>";

            html += "<br><hr>";
                    html += "<h3>Summary of Quality Flags by State for " + metricDisplayName + " (" + startDate + " to " + endDate + ")</h3>";
                    html += "<table><tr><th>State</th><th>Quality Flag</th><th>Count</th></tr>";
                    ArrayList<String[]> summaryGrouped = getQualityFlagSummaryGroupedByState(metric, startDate, endDate);
                    for (String[] row : summaryGrouped) {
                        html += "<tr><td>" + row[0] + "</td><td>" + row[1] + "</td><td>" + row[2] + "</td></tr>";
                    }
                    html += "</table>";
                 }
        
       } catch (Exception e) {
                html += "<h3 class='error'>Invalid date format. Please select a valid date.</h3>"; // CHANGE MADE
            }
    }

        // Close Content div
        html += "</div>"; 
        html += "</div>"; 
        html += "</div>"; 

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

 private ArrayList<String[]> fetchClimateData(String flag, String metric, String start, String end, int pageSize, int offset, String sortBy, String sortOrder) {
        ArrayList<String[]> results = new ArrayList<>();
        String metricColumn = "";
        String qualityColumn = "";

        switch (metric) {
            case "humidity" -> {
                metricColumn = "Humidity";
                qualityColumn = "HumidityQual";
            }
            case "precipitation" -> {
                metricColumn = "Precipitation";
                qualityColumn = "PrecipQual";
            }
            case "max_temp" -> {
                metricColumn = "MaxTemp";
                qualityColumn = "MaxTempQual";
            }
            case "min_temp" -> {
                metricColumn = "MinTemp";
                qualityColumn = "MinTempQual";
            }
            case "evaporation" -> {
                metricColumn = "Evaporation";
                qualityColumn = "EvapQual";
            }
            case "sunshine" -> {
                metricColumn = "Sunshine";
                qualityColumn = "SunshineQual";
            }
            case "okta" -> {
                metricColumn = "Okta";
                qualityColumn = "OKtaQual";
            }
        }

        try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE)) {
            StringBuilder sqlBuilder = new StringBuilder();
            sqlBuilder.append("SELECT location, dmy, ").append(metricColumn).append(", ").append(qualityColumn)
                    .append(" FROM observation WHERE ").append(qualityColumn).append(" = ?")
                    .append(" AND dmy BETWEEN ? AND ?");

          
            if (sortBy != null && !sortBy.isEmpty()) {
                sqlBuilder.append(" ORDER BY ");
                switch (sortBy) {
                    case "location":
                        sqlBuilder.append("location");
                        break;
                    case "dmy":
                        sqlBuilder.append("dmy");
                        break;
                    case "metricValue": 
                        sqlBuilder.append(metricColumn);
                        break;
                    case "qualityFlag": 
                        sqlBuilder.append(qualityColumn);
                        break;
                }
                if (sortOrder != null && (sortOrder.equals("ASC") || sortOrder.equals("DESC"))) {
                    sqlBuilder.append(" ").append(sortOrder);
                } else {
                    sqlBuilder.append(" ASC"); 
                }
            } else {
                sqlBuilder.append(" ORDER BY dmy"); 
            }


            sqlBuilder.append(" LIMIT ? OFFSET ?;");

            PreparedStatement ps = conn.prepareStatement(sqlBuilder.toString());
            ps.setString(1, flag);
            ps.setString(2, start);
            ps.setString(3, end);
            ps.setInt(4, pageSize + 1);
            ps.setInt(5, offset);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String metricValue = rs.getString(metricColumn);
                // Handle metrics
                if (metricValue == null || metricValue.trim().isEmpty()) {
                                 metricValue = "N/A";
                }
                // Handle location
                String locationValue = rs.getString("location");
                if (locationValue == null || locationValue.trim().isEmpty()) {
                    locationValue = "N/A"; 
                }

                // Handle dmy
                String dmyValue = rs.getString("dmy");
                if (dmyValue == null || dmyValue.trim().isEmpty()) {
                    dmyValue = "N/A"; 
                }

                // Handle qualityColumn 
                String qualityFlagValue = rs.getString(qualityColumn);
                if (qualityFlagValue == null || qualityFlagValue.trim().isEmpty()) {
                    qualityFlagValue = "N/A"; 
                }

                String[] row = {
                    locationValue,   
                    dmyValue,        
                    metricValue,     
                    qualityFlagValue 
                };
                results.add(row);
            }
            ps.close();
        } catch (SQLException e) {
            System.err.println("DB Error: " + e.getMessage());
        }

        return results;
    }

private ArrayList<String[]> getQualityFlagSummaryGroupedByState(String metric, String startDate, String endDate) {
        ArrayList<String[]> summary = new ArrayList<>();
        String qualityColumn = "";
        String[] allFlags = {"Y", "N", "W", "S", "I", "X"};

        switch (metric) {
            case "humidity" -> qualityColumn = "HumidityQual";
            case "precipitation" -> qualityColumn = "PrecipQual";
            case "max_temp" -> qualityColumn = "MaxTempQual";
            case "min_temp" -> qualityColumn = "MinTempQual";
            case "evaporation" -> qualityColumn = "EvapQual";
            case "sunshine" -> qualityColumn = "SunshineQual";
            case "okta" -> qualityColumn = "OKtaQual";
        }

        try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE)) {
           String sql = "SELECT s.state, o." + qualityColumn + " AS flag, COUNT(*) AS count " +
                        "FROM observation o JOIN location s ON o.location = s.site " +
                         "WHERE o.dmy BETWEEN ? AND ? " +
                         "GROUP BY s.state, o." + qualityColumn;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, startDate);
            ps.setString(2, endDate);
            ResultSet rs = ps.executeQuery();

            Map<String, Map<String, Integer>> grouped = new TreeMap<>();
            while (rs.next()) {
                String state = rs.getString("state");
                String flag = rs.getString("flag");
                int count = rs.getInt("count");
                grouped.putIfAbsent(state, new HashMap<>());
                grouped.get(state).put(flag, count);
            }

            for (String state : grouped.keySet()) {
                Map<String, Integer> flags = grouped.get(state);
                for (String flag : allFlags) {
                    summary.add(new String[]{state, flag, String.valueOf(flags.getOrDefault(flag, 0))});
                }
            }
        } catch (SQLException e) {
            System.err.println("DB Error (summary grouped by state): " + e.getMessage());
        }

        return summary;
    }
}

