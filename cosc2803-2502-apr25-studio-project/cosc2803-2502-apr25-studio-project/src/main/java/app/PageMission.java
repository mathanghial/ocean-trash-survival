package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//Subtask B - Level 1 - Fletcher

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Our Mission</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        //Get the dropdown icon for topnav
        html = html + "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css'>";
        html = html + "<link rel='icon' href='logo.png'>";
        html = html + "<meta charset='UTF-8'>";
        html = html + "</head>";

        //Add some CSS (internal)
        html = html + """
        <style>
            .mySlides {
             display:none;
             border-radius: 0px 0px 20px 20px;
             width: 100%;
            }

            .mission{   
             padding: 20px 10%;
             background-color: # #E3E1DE;
            }
            .mission h1{    
             font-size: 40px;
            }
            .mission h2{
             font-size: 35px;
            }
            .mission p{
             font-size: 25px;
            }
            .howtouse{
             padding: 20px 10%;
             background-color: #a4b7a2;
            }
            .howtouse h1{
             font-size: 40px;
            }
            .howtouse p{
             font-size: 25px;
            }
            .personas{
             padding: 20px 10%;
             background-color: #E3E1DE;
            }
            .personas h1{
             font-size: 40px;
            }
            .personas p{
             font-size: 25px;
            }
            .members{
             padding: 20px 10%;
             background-color: #44805F;
            }
            .members h1{
                font-size: 40px;
            }
            td {
                border: 2px solid #dddddd;
                text-align: left;   
                padding: 8px;
                vertical-align: top;
            }
            .personas img{
                padding-left: 5px;
            }
        </style>
                """;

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
            <div class="imgslides" style='max-width: 80%; display: flex; justify-content: center; align-items: center; margin: 0 auto;'>
                <img class="mySlides" src="mission1.png" style="display: block; margin: 0 auto;">
                <img class="mySlides" src="mission2.png" style="display: block; margin: 0 auto;">
            </div>
        """;
        //Add javascript to make images change 
        html= html + """
        <script>
            var myIndex = 0;
            carousel();

            function carousel() {
            var i;
            var x = document.getElementsByClassName("mySlides");
            for (i = 0; i < x.length; i++) {
                x[i].style.display = "none";  
            }
            myIndex++;
            if (myIndex > x.length) {myIndex = 1}    
            x[myIndex-1].style.display = "block";  
            setTimeout(carousel, 3000); 
            }
        </script>
                """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <div class='mission'>
                <h1>Our Mission</h1>
                <h2>Now is time to make change happen!</h2>
                <p>We believe that there is a severe lack of access to reliable climate data proving that climate change is real in Australia. We want this to change. We have built this site so anyone can easily, without any qualifications, see the real impact that climate change is having on our nation. No matter who you are, or where you are you can now get access to reliable, easy to access climate data. Now is time to make change happen!</p>
            </div>
            """;

        // How to use site
        html = html + """
            <div id='help' class='howtouse'>
                <h1>How to use this site</h1>
                <p>Begin on the home page to get a quick overview and timeline of the key climate data and information that we have available. Under the Dataset set section you can learn about the reliability quality of our dataset as well as threats to its integrity. The focussed section allows you to filter and view specific data by location, metric and date range—perfect for finding trends in specific areas. In the similarities section, you are able to explore the change of different locations and metrics in relation to one another and how the influence they have on eachother. Our Mission Statement page is where you are now and is a great place to see what we intend to do and understand the audience we are targeting.
When you're ready, click Get Started to dive in.. </p>
                <a href='/page2A.html'><button class='button'>Get Started</button></a>
            </div> 
                """;


        //Personas
        html = html + """
            <div class='personas'>
                <h1>Personas</h1>
                <p>We have designed this site with the following personas in mind:</p>
            """;
                        
                        
        JDBCConnection jdbc = new JDBCConnection();

        // Next we will ask this *class* for the personas
        ArrayList<PERSONA> personas = getPersona();

        html = html + "<table><tr>";

        for (PERSONA p : personas) {
            html = html + "<td>" +
            "<strong><a>Name: </a></strong>" + p.getName() + 
            "<img style='float: right;' src='" + p.getIMG() +"' alt='image of persona' width='100px'>" +
            "<br><strong><a>Age: </a></strong>" + p.getAge() + 
            "<br><strong><a>Ethnicity: </a></strong>" + p.getEthnicity() + 
            "<br><strong><a>Background: </a></strong>" + p.getBackground() + 
            "<br><strong><a>Needs: </a></strong>" + p.getNeeds() + 
            "<br><strong><a>Goals: </a></strong>" + p.getGoals() + 
            "<br><strong><a>Skills: </a></strong>" + p.getSkills()  + 
            "<br><strong><a>Explanation: </a></strong>" + p.getExplanation() + "</td>";
        }
        html = html + "</table>";
        
        html = html + "</div>";

        //Group members
        html = html + """
            <div class='members'>
                <h1>Group Members</h1>
            """;
        // Next we will ask this *class* for the group members
        ArrayList<GROUPMEMBER> groupMembers = getGroupMember();

        html = html + "<table><tr>";
        for (GROUPMEMBER g : groupMembers) {
            html = html + "<td><strong><a>Student ID: </a></strong>" + g.getStudentID() + 
            "<br><strong><a>Name: </a></strong>" + g.getName() + 
            "<br><strong><a>Subtask: </a></strong>" + g.getSubtask() + "</td>";
        }
        html = html + "</table>";
        html = html + "</div>";


        // Close Content div
        html = html + " </div>";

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




    public ArrayList<PERSONA> getPersona() {
        // Create the ArrayList objects to return
        // Create an array called personas
        ArrayList<PERSONA> personas = new ArrayList<PERSONA>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = "SELECT * FROM persona";
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String name     = results.getString("name");
                String img      = results.getString("img");
                String age      = results.getString("age");
                String ethnicity = results.getString("ethnicity");
                String background = results.getString("background");
                String needs     = results.getString("needs");
                String goals     = results.getString("goals");
                String skills    = results.getString("skills");
                String explanation = results.getString("explanation");

                // Create an PERSONA Object
                PERSONA personasObj = new PERSONA(name, img, age, ethnicity, background, needs, goals, skills, explanation);    

                // Add the FLAG object to the flags array
                personas.add(personasObj);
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

        // Finally we return all of the countries
        return personas;
    }

    public ArrayList<GROUPMEMBER> getGroupMember() {
            // Create the ArrayList objects to return
            // Create an array called personas
            ArrayList<GROUPMEMBER> groupMembers = new ArrayList<GROUPMEMBER>();

            // Setup the variable for the JDBC connection
            Connection connection = null;

            try {
                // Connect to JDBC database
                connection = DriverManager.getConnection(JDBCConnection.DATABASE);

                // Prepare a new SQL Query & Set a timeout
                Statement statement = connection.createStatement();
                // put in a timeout incase the db is not running
                statement.setQueryTimeout(30);

                // The SQL Query to be executed 
                String query = "SELECT * FROM groupmember";
                
                // Put the SQL results into a result set
                ResultSet results = statement.executeQuery(query);

                // Process all of the results
                while (results.next()) {
                    // Lookup the columns we need
                    String studentID = results.getString("studentID");
                    String name      = results.getString("name");
                    String subtask   = results.getString("subtask");

                    
                    GROUPMEMBER groupMembersOBJ = new GROUPMEMBER(studentID, name, subtask);    

                    groupMembers.add(groupMembersOBJ);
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

            // Finally we return all of the countries
            return groupMembers;
        }
}