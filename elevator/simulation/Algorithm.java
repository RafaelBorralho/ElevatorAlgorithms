package elevator.simulation;

import java.util.List;

public abstract class Algorithm {

    public Algorithm() {}

    abstract void calculate(List<Elevator> elevators, List<Bob> bobs);
}
