package app;

public class DatasetSummary {
    private String collectionName;
    private String attributeName;
    private String naturalLabel;
    private String description;

    public DatasetSummary(String collectionName, String attributeName, String naturalLabel, String description) {
        this.collectionName = collectionName;
        this.attributeName = attributeName;
        this.naturalLabel = naturalLabel;
        this.description = description;
    }

    // Getter methods
    public String getCollectionName() { 
        return collectionName; 
    }
    
    public String getAttributeName() { 
        return attributeName; 
    }
    
    public String getNaturalLabel() { 
        return naturalLabel; 
    }
    
    public String getDescription() { 
        return description; 
    }
}