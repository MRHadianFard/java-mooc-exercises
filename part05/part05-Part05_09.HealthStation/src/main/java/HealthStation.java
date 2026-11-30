
public class HealthStation {
    
    private int weighings;

    public int weigh(Person person) {
        // return the weight of the person passed as the parameter
        ++weighings;
        return person.getWeight();
    }
    
    public void feed(Person person) {
        int plusPlusWeight = person.getWeight();
        person.setWeight(++plusPlusWeight);
    }
    
    public int weighings() {
        return weighings;
    }

}
