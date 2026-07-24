public class Truck extends Car {

    public Truck(String plate_number) {
        super(plate_number);
    }

    @Override
    public int getMaxSpeed() {
        return 60;
    }
}