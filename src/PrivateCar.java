public class PrivateCar extends Car {

    public PrivateCar(String plate_number) {
        super(plate_number);
    }

    @Override
    public int getMaxSpeed() {
        return 80;
    }
}