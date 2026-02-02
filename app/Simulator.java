

import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class Simulator{
    public static void main(String[] args){
        if (args.length != 1){
            System.err.println("Usage: <scenario.txt>");
        }

        String filename = args[0];
        try {
            
            // Redirection output file
            PrintStream originalOut = System.out;
            PrintStream fileOut = new PrintStream(new FileOutputStream("../simulation.txt"));
            System.setOut(fileOut);

            // Read and validate scenario file
            List<String> lines = readScenarioFile(filename);
            // lines.forEach(line -> System.out.println(line));

            if (lines.isEmpty()){
                throw new InvalidScenarioException("Empty Scenario file");
            }

            // Parse sumation loop (count)
            int simulationCount = Integer.parseInt(lines.get(0).trim());
            if (simulationCount <= 0) throw new InvalidScenarioException("Simulation count must be positive");

            // Create wather tower
            WeatherTower tower = new WeatherTower();

            List<Flyable> aircrafts = new ArrayList<>();
            
            for (int i = 1; i < lines.size(); i++) {
                
                String line = lines.get(i).trim();
                
                if (line.isEmpty()) continue;

                Flyable aircraft = parseAircraft(line);
                aircrafts.add(aircraft);
                aircraft.registerTower(tower);
            }

            for (int i = 0; i < simulationCount; i++){
               tower.changeWeather();
            }

            fileOut.close();
            System.setOut(originalOut);

        } catch (Exception e) {
            System.err.println("Something goes wrong: " + e.getMessage());
        }
    }
    private static List<String> readScenarioFile(String filename) throws IOException{
        List<String> lines = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null){
            lines.add(line);
        }
        reader.close();
        return lines;
    }

    private static Flyable parseAircraft(String line) throws InvalidScenarioException{

        String[] parse = line.split("\\s+");
        if (parse.length != 5) throw new InvalidScenarioException("Invalid aircraft format: " + line);

        try {
            String type = parse[0];
            String name = parse[1];
            
            int longitude = Integer.parseInt(parse[2]);
            int latitude = Integer.parseInt(parse[3]);
            int height = Integer.parseInt(parse[4]);

        
            if (longitude < 0 || latitude < 0 || height < 0) {
                throw new InvalidScenarioException("Invalid coordinates: " + line);
            }

            Coordinates coordinates = new Coordinates(longitude, latitude, height);
            return AircraftFactory.newAircraft(type, name, coordinates);

        } catch (NumberFormatException e) {
            throw new InvalidScenarioException("Invalid number format in line: " + line);
        } catch (IllegalArgumentException e) {
            throw new InvalidScenarioException("Invalid aircraft type in line: " + line);
        }
    }
}
