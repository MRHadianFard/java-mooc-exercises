
import java.util.ArrayList;
import java.util.HashMap;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class VehicleRegistry {
    private HashMap<LicensePlate, String> list;
    
    public VehicleRegistry() {
        
        this.list = new HashMap<>();
        
    }
    
    public boolean add(LicensePlate licensePlate, String owner) {
        
        if (!(this.list.containsKey(licensePlate))) {
            this.list.put(licensePlate, owner);
            return true;
        }
        
        return false;
        
    }
    
    public String get(LicensePlate licensePlate) {
        
        return this.list.get(licensePlate);
        
    }
    
    public boolean remove(LicensePlate licensePlate) {
        
        if ((this.list.containsKey(licensePlate))) {
            this.list.remove(licensePlate);
            return true;
        }
        
        return false;
        
    }
    
    public void printLicensePlates() {
        
        for (LicensePlate object : list.keySet()) {
            System.out.println(object);
        }
        
    }
    
    public void printOwners() {
        
        ArrayList<String> ownerList = new ArrayList<>();
        for (String value : list.values()) {
            if (!(ownerList.contains(value))) {
                System.out.println(value);
                ownerList.add(value);
            }
        }
        
    }
    
}
