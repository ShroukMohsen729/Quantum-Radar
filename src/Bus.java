public class Bus extends Car {

    public Bus(String plate_number) {
        super(plate_number );
    }

    @Override
    public int getMaxSpeed() {
        return 70;
    }
}