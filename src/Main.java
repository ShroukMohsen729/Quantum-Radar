import java.time.LocalDateTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        Car car = new PrivateCar("ABC1234");


        Observation observation = new Observation(
                car,
                LocalDateTime.now(),
                94,
                false
        );


        Radar radar = new Radar();


        
        radar.addRule(new SpeedRule());
        radar.addRule(new SeatbeltRule());


        List<Violation> violations =
                radar.checkObservation(observation);


        
        if (!violations.isEmpty()) {

            Fine fine = new Fine(
                    car.getPlateNumber(),
                    violations
            );

            fine.printFine();
        }
        else {
            System.out.println("No violations");
        }

    }
}
