package elevator.simulation;

public class Bob {

    public static int BOB_HEIGHT = 35;
    public static int BOB_WIDTH = 25;
    public static int BOB_OFFSET = 15;

    int initialFloor;
    int finalFloor;

    public Bob(int initialFloor, int finalFloor) {
        this.initialFloor = initialFloor;
        this.finalFloor = finalFloor;
    }

    public int getInitialFloor() {
        return initialFloor;
    }

    public int getFinalFloor() {
        return finalFloor;
    }
}
