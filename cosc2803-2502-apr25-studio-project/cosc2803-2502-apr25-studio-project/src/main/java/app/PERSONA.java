package app;


public class PERSONA {
    private String name;
    private String img;
    private String age;
    private String ethnicity;
    private String background;
    private String needs;
    private String goals;
    private String skills;
    private String explanation;

 
 


    public PERSONA( String name, String img, String age, String ethnicity, String background, String needs, String goals, String skills, String explanation) {
        this.name = name;
        this.img = img;
        this.age = age;
        this.ethnicity = ethnicity;
        this.background = background;
        this.needs = needs;
        this.goals = goals;
        this.skills = skills;
        this.explanation = explanation;
        
    }

  
    public String getName() {
        return name;
    }

    public String getIMG() {
        return img;
    }
    public String getAge() {
        return age;
    }
    public String getEthnicity() {
        return ethnicity;
    }
    public String getBackground() {
        return background;
    }
    public String getNeeds() {
        return needs;
    }
    public String getGoals() {
        return goals;
    }
    public String getSkills() {
        return skills;
    }
    public String getExplanation() {
        return explanation;
    }
    //ethnicity, background, needs, goals, skills, explanation

}
