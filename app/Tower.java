

import java.util.*;

public class Tower {
    private List<Flyable> flyables = new ArrayList<>();
    
    public void register(Flyable p_flyable){
        flyables.add(p_flyable);
        System.out.println("Tower says: " + getAircraftName(p_flyable) + " registered to weather tower");
    }

    public void unregister(Flyable p_flyable){
        flyables.remove(p_flyable);
        System.out.println("Tower says: " + getAircraftName(p_flyable) + " unregistered from weather tower");
    }

    private String getAircraftName(Flyable p_flyable){
        if (p_flyable instanceof Aircraft){
            Aircraft aircraft = (Aircraft) p_flyable;
             return aircraft.getClass().getSimpleName() + "#" + aircraft.name + "(" + aircraft.id + ")";
        }
        return "UNKNOW";
    }

    protected void conditionChanged(){
        List<Flyable> flyables_cpy = new ArrayList<>(flyables);

        for (Flyable flyable : flyables_cpy){
            flyable.updateConditions();
        }
    }
}
