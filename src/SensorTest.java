
import java.util.Scanner;
import java.util.Random;
public class SensorTest {
    public static double calculateAverage(Sensor[] sensors) {
        if (sensors == null || sensors.length == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (Sensor sensor : sensors) {
            sum += sensor.getReading();
        }
        return sum / sensors.length;
    }
    public static void displaySensors(Sensor[] sensors) {
        for (int i = 0; i < sensors.length; i++) {
            System.out.println("Sensor " + (i + 1) + ": " +
                    sensors[i].getLocation() + " - " +
                    sensors[i].getReading() + "°C");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Sensor[] sensors = new Sensor[5];
        for (int i = 0; i < sensors.length; i++) {
            System.out.println("\nSensor " + (i + 1) + ":");

            System.out.print("Enter location: ");
            String location = scanner.nextLine();

            System.out.print("Enter temperature reading (-50.0 to 50.0): ");
            double reading = scanner.nextDouble();
            scanner.nextLine();
            sensors[i] = new Sensor(location, reading);
            if (reading < -50.0 || reading > 50.0) {
                System.out.println("  (Reading " + reading + " was out of range. Set to 0.0)");
            }
        }
        displaySensors(sensors);
        double averageTemperature = calculateAverage(sensors);
        System.out.println("Average temperature: " + averageTemperature + "°C");

        System.out.println("\n" + "=".repeat(50));
        System.out.println("\nOPTION 2: Generate random sensor data");

        Sensor[] randomSensors = new Sensor[5];
        String[] locations = {"Living Room", "Bedroom", "Kitchen", "Basement", "Attic",
                "Garage", "Office", "Bathroom", "Hallway", "Balcony"};
        for (int i = 0; i < randomSensors.length; i++) {
            String location = locations[random.nextInt(locations.length)] + " " + (i + 1);
            double reading = -60 + (120 * random.nextDouble());

            randomSensors[i] = new Sensor(location, reading);

            System.out.println("Sensor " + (i + 1) + ": " + location +
                    " - Initial reading: " + String.format("%.2f", reading) + "°C");
            if (reading < -50.0 || reading > 50.0) {
                System.out.println("  (Reading out of range, set to 0.0)");
            }
        }
        displaySensors(randomSensors);

        double randomAverage = calculateAverage(randomSensors);
        System.out.println("Average temperature (random sensors): " +
                String.format("%.2f", randomAverage) + "°C");
    }
}