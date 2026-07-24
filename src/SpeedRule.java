public class SpeedRule implements Rule {

    @Override
    public Violation check(Observation observation) {

        if (observation.getSpeed() > observation.getCar().getMaxSpeed()) {

            return new SpeedViolation(
                "Speed of " + observation.getSpeed()
                + " exceeded max allowed "
                + observation.getCar().getMaxSpeed(),
                300
            );
        }

        return null;
    }
}
