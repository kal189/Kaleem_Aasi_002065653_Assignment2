package model;

import java.util.ArrayList;

/**
 *
 * @author aasikaleem
 */
public class VitalSignsHistory {
    
    ArrayList<VitalSigns> history;
    
    public VitalSignsHistory() {
        this.history = new ArrayList<>();
    }
    
    public ArrayList<VitalSigns> getHistory() {
        return history;
    }
    
    public void setHistory(ArrayList<VitalSigns> history) {
        this.history = history;
    }
    
    public VitalSigns addNewVital() {
        VitalSigns newVital = new VitalSigns();
        
        history.add(newVital);
        return newVital;
    }
    
    public void deleteVital(VitalSigns vs) {
        history.remove(vs);
    }
}