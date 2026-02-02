

public class AircraftFactory {
    private static long p_id = 1;

    public static Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates){
        long id = p_id++;

        switch (p_type.toLowerCase()) {
            case "helicopter":
                return new Helicopter(id, p_name, p_coordinates);
            case "jetplane":
                return new JetPlane(id, p_name, p_coordinates);
            case "baloon":
                return new Baloon(id, p_name, p_coordinates);
            default:
                throw new IllegalArgumentException("Invalid Aircraft type: "+ p_type +".");
        }
    }
    
}
