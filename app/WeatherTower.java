

public class WeatherTower extends Tower {
    public static String getWeather(Coordinates p_coordinates){
        return WeatherProvider.getInstance().getCurrentWeather(p_coordinates);
    }
    public void changeWeather(){
        conditionChanged();
    }
}
