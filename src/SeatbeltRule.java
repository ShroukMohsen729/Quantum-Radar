public class SeatbeltRule implements Rule {

    @Override
    public Violation check(Observation observation) {

        if (!observation.isSeatbeltFastened()) {

            return new SeatbeltViolation(
                "Seatbelt not fastened",
                100
            );
        }

        return null;
    }
}