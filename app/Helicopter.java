

public class Helicopter extends Aircraft{

    public Helicopter(long p_id, String p_name, Coordinates p_coordinates){
        super(p_id, p_name, p_coordinates);
    }
    
    public void updateConditions(){
        String weather = WeatherTower.getWeather(coordinates);
        String message ="";

        int newLatitude = coordinates.getLatitude();
        int newLongitude  = coordinates.getLongitude();
        int newHeht = coordinates.getHeight();

        switch (weather) {
            case "SUN":
                newLongitude  += 10;
                newHeht  += 2;
                message = "This is hot.";
                break;
            case "FOG":
                newLongitude += 1;
                message = "Can't see anything in this fog!";
                break;
            case "SNOW":
                newHeht -= 12;
                message = "My rotor is going to freeze!";
                break;
            case "RAIN":
                newLongitude += 5;
                message = "Ugh, it's raining. Better find shelter.";
                break;
        }

        newHeht = Math.max(0, Math.min(100, newHeht));
        if (newHeht > 0){
            coordinates = new Coordinates(Math.max(0, newLongitude), Math.max(0, newLatitude), newHeht);
        }
        
        System.out.println("Helicopter#" + name + "(" + id + "): " + message);

        if (newHeht <= 0){
            System.out.println("Helicopter#" + name + "(" + id + ") landing." );
            weatherTower.unregister(this);
        }
    }
}
