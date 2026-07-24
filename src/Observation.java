import java.time.LocalDateTime;

public class Observation {

    private Car car;
    private LocalDateTime date;
    private int speed;
    private boolean seatbelt;

    public Observation(Car car, LocalDateTime date, int speed, boolean seatbelt) {
        this.car = car;
        this.date = date;
        this.speed = speed;
        this.seatbelt = seatbelt;
    }

    public Car getCar() {
        return car;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbelt;
    }

    public LocalDateTime getDate() {
        return date;
    }
}