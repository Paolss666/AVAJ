

public class JetPlane extends Aircraft{

    public JetPlane(long p_id, String p_name, Coordinates p_coordinates){
        super(p_id, p_name, p_coordinates);
    }

        String weather = WeatherTower.getWeather(coordinates);

        int newLttde = coordinates.getLatitude();
        int newLng  = coordinates.getLongitude();
        int newHeht = coordinates.getHeight();

    public void updateConditions(){
        String weather = WeatherTower.getWeather(coordinates);
        String message ="";

        int newLttde = coordinates.getLatitude();
        int newLng  = coordinates.getLongitude();
        int newHeht = coordinates.getHeight();

        switch (weather) {
            case "SUN":
                newLttde  += 10;
                newHeht  += 2;
                message = "Let's enjoy the good weather and take some pics.";
                break;
            case "FOG":
                newLttde += 1;
                message = "Flying through fog is dangerous.";
                break;
            case "SNOW":
                newHeht -= 7;
                message = "OMG! Winter is coming!";
                break;
            case "RAIN":
                newLttde += 5;
                message = "It's raining. Better watch out for lightings.";
                break;
        }

        newHeht = Math.max(0, Math.min(100, newHeht));
        if (newHeht > 0){
            coordinates = new Coordinates(Math.max(0, newLng), Math.max(0, newLttde), newHeht);
        }
        
        System.out.println("JetPlane#" + name + "(" + id + "): " + message);

        if (newHeht <= 0){
             System.out.println("JetPlane#" + name + "(" + id + ") landing." );
            weatherTower.unregister(this);
        }
    }
}