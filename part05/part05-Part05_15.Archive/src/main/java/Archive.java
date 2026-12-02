/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class Archive {
    private String identifier;
    private String name;
    
    public Archive(String id, String name) {
        this.identifier = id;
        this.name = name;
    }
    
    public String getId() {
        return this.identifier;
    }
    
    public String getName() {
        return name;
    }
    
    public boolean equals(Object compared) {
        if (this == compared) {
            return true;
        }
        
        if (!(compared instanceof Archive)) {
            return false;
        }
        
        Archive comparedArchive = (Archive) compared;
        
        if (this.identifier.equals(comparedArchive.identifier)) {
            return true;
        }
        
        return false;
    }
}
