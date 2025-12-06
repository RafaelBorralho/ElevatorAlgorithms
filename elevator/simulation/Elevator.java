package elevator.simulation;

import java.awt.*;

import static elevator.simulation.ElevatorSystem.FLOOR_HEIGHTS;

class Elevator {

    public int x, y;
    public Integer nextFloor = null;
    public Color color;
    private boolean moving = false;
    private boolean openingDoors = false;

    public static final int DOOR_WIDTH = 40;
    public static final int DOOR_HEIGHT = 100;
    public static final int ELEVATOR_WIDTH = 100;
    public static final int ELEVATOR_HEIGHT = 110;

    public Elevator(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setNextFloor(int nextFloor) {
        this.nextFloor = nextFloor;
    }

    public void assessIsMoving() {
        moving = nextFloor != null && !FLOOR_HEIGHTS.get(nextFloor).equals(y);
    }

    public boolean isMoving() {
        return moving;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public boolean isOpeningDoors() {
        return openingDoors;
    }

    public void setOpeningDoors(boolean openingDoors) {
        this.openingDoors = openingDoors;
    }
}
