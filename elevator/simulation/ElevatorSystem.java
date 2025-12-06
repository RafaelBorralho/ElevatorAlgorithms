package elevator.simulation;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static elevator.simulation.Simple2DAnimation.CANVA_HEIGHT;
import static elevator.simulation.Simple2DAnimation.CANVA_WIDTH;

public class ElevatorSystem {

    public static final int NUM_ELEVATORS = 1;
    public static final int NUM_FLOORS = 5;

    public static final List<Integer> FLOOR_HEIGHTS = new ArrayList<>(NUM_FLOORS);

    public final List<Elevator> elevators = new ArrayList<>(NUM_ELEVATORS);
    private List<Bob> bobs = new ArrayList<>();
    private final Algorithm algorithm;

    public ElevatorSystem() {
        this.algorithm = new FifoAlgorithm();
        for(int i = 0; i<NUM_ELEVATORS; i++) {
            elevators.add(new Elevator(((i+1) * CANVA_WIDTH) / (NUM_ELEVATORS+1), getFloorHeight(0), Color.CYAN));
        }
    }

    public void calculate() {
        algorithm.calculate(elevators, bobs);
    }

    public static int getFloorHeight(int i) {
        int reversedFloor = (NUM_FLOORS - 1) - i;
        return (reversedFloor+1) * CANVA_HEIGHT / (NUM_FLOORS+1);
    }

    public List<Bob> getBobs() {
        return bobs;
    }

    public void addBob(Bob bob) {
        bobs.add(bob);
    }
}
