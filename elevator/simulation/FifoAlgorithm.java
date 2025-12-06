package elevator.simulation;

import java.util.List;

import static elevator.simulation.ElevatorSystem.FLOOR_HEIGHTS;

public class FifoAlgorithm extends Algorithm{

    public FifoAlgorithm() {}

    @Override
    void calculate(List<Elevator> elevators, List<Bob> bobs) {
        Elevator elevator = elevators.getFirst();
        if(!elevator.isMoving()) {
            int currentFloor = FLOOR_HEIGHTS.indexOf(elevator.y);;
            if(!bobs.isEmpty() && bobs.stream().anyMatch(bob -> bob.initialFloor == currentFloor)) {
                elevator.setOpeningDoors(true);
                bobs.removeIf(bob -> bob.initialFloor == currentFloor);
            }
        }
        if(!bobs.isEmpty()) {
            elevator.setNextFloor(bobs.getFirst().initialFloor);
        }

    }
}
