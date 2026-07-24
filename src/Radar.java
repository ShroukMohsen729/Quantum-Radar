import java.util.ArrayList;
import java.util.List;

public class Radar {

    private List<Rule> rules;

    public Radar() {
        rules = new ArrayList<>();
    }


    public void addRule(Rule rule) {
        rules.add(rule);
    }


    public List<Violation> checkObservation(Observation observation) {

        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {

            Violation violation = rule.check(observation);

            if (violation != null) {
                violations.add(violation);
            }
        }

        return violations;
    }
}