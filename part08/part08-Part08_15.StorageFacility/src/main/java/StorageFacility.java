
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
public class StorageFacility {

    private HashMap<String, ArrayList<String>> list;

    public StorageFacility() {
        this.list = new HashMap<>();
    }

    public void add(String unit, String item) {
        this.list.putIfAbsent(unit, new ArrayList<>());
        this.list.get(unit).add(item);
    }

    public ArrayList<String> contents(String storageUnit) {
        return this.list.getOrDefault(storageUnit, new ArrayList<>());
    }

    public void remove(String storageUnit, String item) {
        if (this.list.containsKey(storageUnit)) {
            ArrayList<String> arrayList = this.list.get(storageUnit);
            arrayList.remove(item);

            if (arrayList.isEmpty()) {
                this.list.remove(storageUnit);
            }
        }
    }

    public ArrayList<String> storageUnits() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (String obj : this.list.keySet()) {
            if (!(this.list.get(obj).isEmpty())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
