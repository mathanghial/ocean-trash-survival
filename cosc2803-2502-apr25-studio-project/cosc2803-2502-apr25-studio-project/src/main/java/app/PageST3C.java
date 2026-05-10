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
public class PageST3C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3C.html";

    @Override
    public void handle(Context context) throws Exception {
        String userInputStation = context.queryParam("referenceStation");
        String referenceStationId = null;

        if (userInputStation != null && !userInputStation.isEmpty()) {
               try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE);
                         PreparedStatement ps = conn.prepareStatement(
                      "SELECT site FROM location WHERE LOWER(name) = LOWER(?) OR site = ?"
                    )) {
                    ps.setString(1, userInputStation);
                    ps.setString(2, userInputStation); // support exact site ID too
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                           referenceStationId = rs.getString("site"); // store the correct site code
                    }
                }catch (SQLException e) {
                       System.err.println("DB Error resolving station name: " + e.getMessage());
                }
        }

        
        String referenceMetric = context.queryParam("referenceMetric");
        if (referenceMetric != null) {
               referenceMetric = referenceMetric.toLowerCase();
        }

        String startYear = context.queryParam("startYear");
        String endYear = context.queryParam("endYear");
        String aggregationPeriod = context.queryParam("aggregationPeriod");
        if (aggregationPeriod != null) {
             aggregationPeriod = aggregationPeriod.toLowerCase();
        }
 
        String numCorrelatedMetrics = context.queryParam("numCorrelatedMetrics"); 

        
        String refMetricDisplayName = "Reference Metric";
        if (referenceMetric != null) {
            switch (referenceMetric) {
                case "humidity":
                    refMetricDisplayName = "Humidity";
                    break;
                case "Precipitation":
                    refMetricDisplayName = "Precipitation";
                    break;
                case "max_temp":
                    refMetricDisplayName = "Max Temperature";
                    break;
                case "min_temp":
                    refMetricDisplayName = "Min Temperature";
                    break;
                case "evaporation":
                    refMetricDisplayName = "Evaporation";
                    break;
                case "sunshine":
                    refMetricDisplayName = "Sunshine";
                    break;
                case "okta":
                    refMetricDisplayName = "Cloud Cover";
                    break;
                default:
                    refMetricDisplayName = "Reference Metric";
            }
        }
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Impact of One Metric on Others</title>";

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
                    <li><a href='/pageSimilarties.html'>Similarities</a></li>
                    <li>How Metrics Impact Each Other</li>
                </ul>
                <h1>Exploring the impact one metric has on other metrics</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Info Topbar
        html = html + """
                <div class='topbar'>
                    <p>This page allows you to analyze how different climate metrics at a single weather station change in similar ways over a selected period, to understand potential correlations.</p>
                </div>
                <hr>
                """;

        // Filter Sidebar
        html += "<div class='row'>";
        html += "<div class='sidebar'>";
        html += "<form method='get' action='/page3C.html'>";
        html += "<h3>Filter</h3>";

        // Reference Weather Station 
        html += "<label>Reference Weather Station <span class='tooltip'>?<span class='tooltiptext'>Choose a weather station to analyze.</span></span></label><br>";
        html += "<input list='stationOptions' name='referenceStation' required placeholder='Select a station'" +
        (referenceStationId != null ? " value='" + referenceStationId + "'" : "") + ">";
        html += "<datalist id='stationOptions'>";
        try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE);
              Statement stmt = conn.createStatement();
              ResultSet rs = stmt.executeQuery("SELECT site, name FROM location ORDER BY name ASC")) {
           while (rs.next()) {
              String site = rs.getString("site");
              String name = rs.getString("name");
              html += "<option value='" + site + "' label='" + name + " (" + site + ")'>";
           }
        } catch (SQLException e) {
             System.err.println("DB Error fetching locations: " + e.getMessage());
             html += "<option value=''>Error loading stations</option>";
        }
        html += "</datalist><br><br>";

        // Reference Climate Metric 
        html += "<label>Reference Climate Metric <span class='tooltip'>?<span class='tooltiptext'>Choose a primary metric to compare others against.</span></span></label><br>";
        html += "<input list='referenceMetricOptions' name='referenceMetric' required placeholder='Select a metric'" + 
              (referenceMetric != null ? " value='" + referenceMetric + "'" : "") + ">";
        html += "<datalist id='referenceMetricOptions'>";
        html += "<option value='humidity'>";
        html += "<option value='Precipitation'>";
        html += "<option value='max_temp'>";
        html += "<option value='min_temp'>";
        html += "<option value='evaporation'>";
        html += "<option value='sunshine'>";
        html += "<option value='okta'>";
        html += "</datalist><br><br>";

        // Start Year
       html += "<label>Start Year <span class='tooltip'>?<span class='tooltiptext'>Start year for the analysis period (1970-2020).</span></span></label><br>";
       html += "<input type='number' name='startYear' min='1970' max='2020' required placeholder='Select one'" +
        (startYear != null ? " value='" + startYear + "'" : "") + "><br><br>";

       // End Year
      html += "<label>End Year <span class='tooltip'>?<span class='tooltiptext'>End year for the analysis period (1970-2020).</span></span></label><br>";
       html += "<input type='number' name='endYear' min='1970' max='2020' required placeholder='Select one'" +
        (endYear != null ? " value='" + endYear + "'" : "") + "><br><br>";

      // Aggregation Period 
      html += "<label>Aggregate By <span class='tooltip'>?<span class='tooltiptext'>Choose how to group the data over time.</span></span></label><br>";
      html += "<input list='aggregationOptions' name='aggregationPeriod' required placeholder='Select grouping'" +
          (aggregationPeriod != null ? " value='" + aggregationPeriod + "'" : "") + ">";
      html += "<datalist id='aggregationOptions'>";
      html += "<option value='half_decade'>";
      html += "<option value='decade'>";
      html += "</datalist><br><br>";

      // Number of Correlated Metrics
      html += "<label>Number of Correlated Metrics <span class='tooltip'>?<span class='tooltiptext'>How many most correlated metrics to display.</span></span></label><br>";
      html += "<input type='number' name='numCorrelatedMetrics' min='1' max='6' placeholder='Select one' required"; 
      if (numCorrelatedMetrics != null) {
               html += " value='" + numCorrelatedMetrics + "'";
      }
      html += "><br><br>";

      // Buttons 
      html += "<button type='submit' class='apply'>Apply</button>";
      html += "<a href='/page3C.html' class='reset'>Reset</a>";
      html += "</form>";
      html += "</div>";



       html += "<div class='mainbox'>";

        // Conditional display based on filter application
        if (referenceStationId == null || referenceMetric == null || startYear == null || endYear == null || aggregationPeriod == null) {
            html += "<h3>Please apply filters to view results!</h3>";
        } else {
            try {
                int startY = Integer.parseInt(startYear);
                int endY = Integer.parseInt(endYear);
                int numMetrics = Integer.parseInt(numCorrelatedMetrics);

                if (startY > endY) {
                    html += "<h3 class='error'>Error: Start year cannot be after End year. Please select a valid year range.</h3>";
                } else {
                   
                    String stationName = getStationName(referenceStationId);
                    

                     Map<String, Integer> displayPeriods = calculatePeriodBounds(startY, endY, aggregationPeriod);
                     int displayPeriod1Start = displayPeriods.get("period1Start");
                     int displayPeriod1End = displayPeriods.get("period1End");
                     int displayPeriod2Start = displayPeriods.get("period2Start");
                     int displayPeriod2End = displayPeriods.get("period2End");
                     
                     String periodDisplay = getPeriodDisplay(displayPeriod1Start, displayPeriod2End, aggregationPeriod);

                    html += "<h3>Metrics Correlated with " + refMetricDisplayName + " at " + stationName + " (" + periodDisplay + ")</h3>";
                    html += "<p>This table shows how other climate metrics at " + stationName + " tend to change in similar (or opposite) ways to " + refMetricDisplayName + " over the selected period. </p>";
                    html += "<p>Positive correlation suggests they increase/decrease together. Negative correlation suggests one increases while the other decreases.</p>";

                    html += "<table>";
                    html += "<tr>";
                    html += "<th>Metric Name</th>";
                  
                   

                    html += "<th>Total (" + displayPeriod1Start + "-" + displayPeriod1End + ")</th>";
                    html += "<th>Total (" + displayPeriod2Start + "-" + displayPeriod2End + ")</th>";
                    html += "<th>Change (%)</th>";
                    html += "<th>Metric Trend (correlation)</th>";
                    html += "</tr>";


                   
                    List<Map<String, String>> correlatedMetrics = getCorrelatedMetrics(
                        referenceStationId, referenceMetric, startY, endY, aggregationPeriod, numMetrics
                    );

                    if (correlatedMetrics.isEmpty()) {
                        html += "<tr><td colspan='5'>No correlated data found for the selected criteria.</td></tr>";
                    } else {
                        for (Map<String, String> metricData : correlatedMetrics) {
                            html += "<tr>";
                            html += "<td>" + metricData.get("Metric Name") + "</td>";
                            html += "<td>" + metricData.get("Total Period 1") + "</td>";
                            html += "<td>" + metricData.get("Total Period 2") + "</td>";
                            html += "<td>" + metricData.get("Change (%)") + "</td>";
                            html += "<td>" + metricData.get("Metric Trend (correlation)") + "</td>";
                            html += "</tr>";
                        }
                    }

                    html += "</table>";
                }
            } catch (NumberFormatException e) {
                html += "<h3 class='error'>Error: Invalid year or number input. Please enter valid numbers.</h3>";
            } catch (Exception e) {
                html += "<h3 class='error'>An error occurred while fetching data: " + e.getMessage() + "</h3>";
                e.printStackTrace(); 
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
        
        context.contentType("text/html; charset=UTF-8");


        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }

    private String getStationName(String siteId) {
        String stationName = "Unknown Station";
        try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE);
             PreparedStatement ps = conn.prepareStatement("SELECT name FROM location WHERE site = ?")) {
            ps.setString(1, siteId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                stationName = rs.getString("name");
            }
        } catch (SQLException e) {
            System.err.println("DB Error fetching station name: " + e.getMessage());
        }
        return stationName;
    }

    // Helper method for display period
    private String getPeriodDisplay(int startYear, int endYear, String aggregationPeriod) {
        String periodDisplay = startYear + "-" + endYear;
        switch (aggregationPeriod) {
            case "year":
                periodDisplay = startYear + " to " + endYear + " (Yearly)";
                break;
            case "half_decade":
                periodDisplay = startYear + " to " + endYear + " (Half-Decade)";
                break;
            case "decade":
                periodDisplay = startYear + " to " + endYear + " (Decade)";
                break;
            
        }
        return periodDisplay;
    }

    private List<Map<String, String>> getCorrelatedMetrics(
            String referenceStationId, String referenceMetric, int startYear, int endYear, String aggregationPeriod, int numMetrics) throws SQLException {
        

        Map<String, Integer> periods = calculatePeriodBounds(startYear, endYear, aggregationPeriod);
        int period1Start = periods.get("period1Start");
        int period1End = periods.get("period1End");
        int period2Start = periods.get("period2Start");
        int period2End = periods.get("period2End");

        List<Map<String, String>> correlatedMetrics = new ArrayList<>();

        
        Map<String, String> metricColumnMap = new HashMap<>();
        metricColumnMap.put("humidity", "Humidity");
        metricColumnMap.put("precipitation", "Precipitation");
        metricColumnMap.put("max_temp", "MaxTemp");
        metricColumnMap.put("min_temp", "MinTemp");
        metricColumnMap.put("evaporation", "Evaporation");
        metricColumnMap.put("sunshine", "Sunshine");
        metricColumnMap.put("okta", "Okta");

        String refMetricCol = metricColumnMap.get(referenceMetric);
        if (refMetricCol == null) {
            throw new IllegalArgumentException("Invalid reference metric provided.");
        }

        List<String> allMetricsKeys = new ArrayList<>(metricColumnMap.keySet());
        

        try (Connection conn = DriverManager.getConnection(JDBCConnection.DATABASE)) {
         
            // COALESCE added to handle NULL values, treating them as 0 for sum
            
            String sqlRefMetric = String.format(
                    "SELECT " +
                    "  CAST(SUM(CASE WHEN CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ? THEN COALESCE(%s, 0) ELSE 0 END) AS REAL) AS total_period1, " +
                    "  CAST(SUM(CASE WHEN CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ? THEN COALESCE(%s, 0) ELSE 0 END) AS REAL) AS total_period2 " +
                    "FROM observation " +
                    "WHERE UPPER(location) = UPPER(?) AND CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ?;",
                     refMetricCol, refMetricCol
             );
            

            double refTotal1 = 0;
            double refTotal2 = 0;

            try (PreparedStatement psRef = conn.prepareStatement(sqlRefMetric)) {
                psRef.setInt(1, period1Start);
                psRef.setInt(2, period1End);
                psRef.setInt(3, period2Start);
                psRef.setInt(4, period2End);
                psRef.setString(5, referenceStationId);
                psRef.setInt(6, startYear);
                psRef.setInt(7, endYear);

                ResultSet rsRef = psRef.executeQuery();
                if (rsRef.next()) {
                    refTotal1 = rsRef.getDouble("total_period1");
                    refTotal2 = rsRef.getDouble("total_period2");
                }
            }
            System.out.println("DEBUG: Reference Metric (" + referenceMetric + ") - Period1: " + refTotal1 + ", Period2: " + refTotal2);

            // Calculate percentage change for the reference metric
            double refChange = (refTotal1 != 0) ? ((refTotal2 - refTotal1) / refTotal1) * 100 : 0;

            
            Map<String, String> refData = new HashMap<>();
            refData.put("Metric Name", getMetricDisplayName(referenceMetric));
            refData.put("Total Period 1", formatMetricValue(referenceMetric, refTotal1));
            refData.put("Total Period 2", formatMetricValue(referenceMetric, refTotal2));
            refData.put("Change (%)", String.format("%.2f%%", refChange));
            refData.put("Metric Trend (correlation)", "(selected)");
            correlatedMetrics.add(refData);


            
            List<Map<String, Object>> comparisonList = new ArrayList<>();

            for (String currentMetricKey : allMetricsKeys) {
                if (currentMetricKey.equals(referenceMetric)) {
                    continue; 
                }

                String currentMetricCol = metricColumnMap.get(currentMetricKey);
                if (currentMetricCol == null) continue; 

               
                
               String sqlCurrentMetric = String.format(
                       "SELECT " +
                       "  CAST(SUM(CASE WHEN CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ? THEN COALESCE(%s, 0) ELSE 0 END) AS REAL) AS total_period1, " +
                       "  CAST(SUM(CASE WHEN CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ? THEN COALESCE(%s, 0) ELSE 0 END) AS REAL) AS total_period2 " +
                        "FROM observation " +
                        "WHERE UPPER(location) = UPPER(?) AND CAST(STRFTIME('%%Y', dmy) AS INTEGER) BETWEEN ? AND ?;",
                         currentMetricCol, currentMetricCol
                );
                

                double currentTotal1 = 0;
                double currentTotal2 = 0;

                try (PreparedStatement psCurrent = conn.prepareStatement(sqlCurrentMetric)) {
                    psCurrent.setInt(1, period1Start);
                    psCurrent.setInt(2, period1End);
                    psCurrent.setInt(3, period2Start);
                    psCurrent.setInt(4, period2End);
                    psCurrent.setString(5, referenceStationId);
                    psCurrent.setInt(6, startYear);
                    psCurrent.setInt(7, endYear);

                    ResultSet rsCurrent = psCurrent.executeQuery();
                    if (rsCurrent.next()) {
                        currentTotal1 = rsCurrent.getDouble("total_period1");
                        currentTotal2 = rsCurrent.getDouble("total_period2");
                    }
                }
                System.out.println("DEBUG: Metric (" + currentMetricKey + ") - Period1: " + currentTotal1 + ", Period2: " + currentTotal2);

                double currentChange = (currentTotal1 != 0) ? ((currentTotal2 - currentTotal1) / currentTotal1) * 100 : 0;

               
                String trend;
                
                if ((refChange >= 0 && currentChange >= 0) || (refChange < 0 && currentChange < 0)) {
                    trend = "Positive correlation";
                } else {
                    trend = "Negative correlation";
                }
                // Neutral correlation for very small changes or if one is zero and other is small
                if (Math.abs(refChange) < 0.1 || Math.abs(currentChange) < 0.1 || (Math.signum(refChange) != Math.signum(currentChange) && Math.abs(refChange) < 1 && Math.abs(currentChange) < 1)) {
                     trend = "Neutral correlation";
                }

                Map<String, Object> comparisonData = new HashMap<>();
                comparisonData.put("Metric Name", getMetricDisplayName(currentMetricKey));
                comparisonData.put("Total Period 1", formatMetricValue(currentMetricKey, currentTotal1));
                comparisonData.put("Total Period 2", formatMetricValue(currentMetricKey, currentTotal2));
                comparisonData.put("Change (%)", String.format("%.2f%%", currentChange));
                comparisonData.put("Metric Trend (correlation)", trend);
                comparisonData.put("Similarity Score", Math.abs(refChange - currentChange)); 
                comparisonList.add(comparisonData);
            }

            // Sort and return top N correlated metrics
            comparisonList.sort((m1, m2) -> Double.compare(
                (Double) m1.get("Similarity Score"),
                (Double) m2.get("Similarity Score")
            ));

            for (int i = 0; i < Math.min(numMetrics, comparisonList.size()); i++) {
                Map<String, Object> data = comparisonList.get(i);
                Map<String, String> resultRow = new HashMap<>();
                resultRow.put("Metric Name", (String) data.get("Metric Name"));
                resultRow.put("Total Period 1", (String) data.get("Total Period 1"));
                resultRow.put("Total Period 2", (String) data.get("Total Period 2"));
                resultRow.put("Change (%)", (String) data.get("Change (%)"));
                resultRow.put("Metric Trend (correlation)", (String) data.get("Metric Trend (correlation)"));
                correlatedMetrics.add(resultRow);
            }

        } catch (SQLException e) {
            System.err.println("DB Error in getCorrelatedMetrics: " + e.getMessage());
            throw e;
        }

        return correlatedMetrics;
    }

    private Map<String, Integer> calculatePeriodBounds(int startYear, int endYear, String aggregationPeriod) {
    Map<String, Integer> bounds = new HashMap<>();
    int periodSize = "half_decade".equals(aggregationPeriod) ? 5 : 10;
    
    // First period covers first 'periodSize' years
    bounds.put("period1Start", startYear);
    bounds.put("period1End", Math.min(startYear + periodSize - 1, endYear));
    
    // Second period covers remaining years
    bounds.put("period2Start", Math.min(bounds.get("period1End") + 1, endYear));
    bounds.put("period2End", endYear);
    
    return bounds;
}

    // Helper to get display name for metrics
    private String getMetricDisplayName(String metricKey) {
        return switch (metricKey) {
            case "humidity" -> "Humidity";
            case "precipitation" -> "Precipitation";
            case "max_temp" -> "Max Temperature";
            case "min_temp" -> "Min Temperature";
            case "evaporation" -> "Evaporation";
            case "sunshine" -> "Sunshine";
            case "okta" -> "Cloud Cover";
            default -> metricKey; 
        };
    }

    // Helper to format metric values with units
    private String formatMetricValue(String metricKey, double value) {
        String unit = "";
        switch (metricKey) {
            case "humidity": unit = " %"; break;
            case "Precipitation": unit = " mm"; break;
            case "max_temp":
            case "min_temp": unit = "&deg;C"; break;
            case "evaporation": unit = " mm"; break;
            case "sunshine": unit = " hours"; break;
            case "okta": unit = " oktas"; break;
        }
        return String.format("%.2f%s", value, unit);
    }
}
