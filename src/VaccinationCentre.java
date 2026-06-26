import java.util.ArrayList;
import java.util.List;

public class VaccinationCentre {
    private String centreID;
    private String locationName;
    private String operationalHours;
    
    // Composition (Directed Association): Indicated by the black diamond in UML
    private List<VaccineStock> stocks; 

    // Constructor explicitly matches: +VaccinationCentre(centreID: String, locationName: String)
    public VaccinationCentre(String centreID, String locationName) {
        this.centreID = centreID;
        this.locationName = locationName;
        this.operationalHours = "08:00-17:00";
        
        // Composition requirement: Stocks are instantiated intrinsically with the Centre
        this.stocks = new ArrayList<>(); 
    }

    // Only one method is defined in the UML
    public String getCentreID() { 
        return centreID; 
    }
}