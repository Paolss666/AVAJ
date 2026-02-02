

public class Baloon extends Aircraft{

    public Baloon(long p_id, String p_name, Coordinates p_coordinates){
        super(p_id, p_name, p_coordinates);
    }

    public void updateConditions(){
        String weather = WeatherTower.getWeather(coordinates);
        String message ="";

        int newLttde = coordinates.getLatitude();
        int newLng  = coordinates.getLongitude();
        int newHeht = coordinates.getHeight();

        switch (weather) {
            case "SUN":
                newLng  += 2;
                newHeht  += 4;
                message = "Let's enjoy the good weather and take some pics.";
                break;
            case "FOG":
                newLng -= 3;
                message = "Damn this fog.";
                break;
            case "SNOW":
                newHeht -= 15;
                message = "It's snowing. We're gonna crash.";
                break;
            case "RAIN":
                newHeht -= 5;
                message = "Damn you rain! You messed up my balloon.";
                break;
        }

        newHeht = Math.max(0, Math.min(100, newHeht));
        if (newHeht > 0){
            coordinates = new Coordinates(Math.max(0, newLng), Math.max(0, newLttde), newHeht);
        }
        
        System.out.println("Balloon#" + name + "(" + id + "): " + message);

        if (newHeht <= 0){
             System.out.println("Balloon#" + name + "(" + id + ") landing." );
             weatherTower.unregister(this);
        }
    }
}
