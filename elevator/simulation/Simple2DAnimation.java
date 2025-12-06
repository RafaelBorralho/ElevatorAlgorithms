package elevator.simulation;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import static elevator.simulation.Bob.*;
import static elevator.simulation.Elevator.*;
import static elevator.simulation.ElevatorSystem.*;

public class Simple2DAnimation extends JPanel implements ActionListener {

    ElevatorSystem elevatorSystem;

    public static final int CANVA_WIDTH = 720;
    public static final int CANVA_HEIGHT = 845;
    public static final int ELEVATOR_VEL = 1;
    public static final int FLOOR_BASE_HEIGHT = 5;

    static void main(String[] args) {
        JFrame frame = new JFrame("Java2D Animation Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 1000);
        ElevatorSystem elevatorSystem = new ElevatorSystem();
        frame.add(new Simple2DAnimation(elevatorSystem));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public Simple2DAnimation(ElevatorSystem elevatorSystem) {

        this.elevatorSystem = elevatorSystem;

        for(int i=0; i< NUM_FLOORS; i++) {
            FLOOR_HEIGHTS.add(getFloorHeight(i));
        }

        for(int i=0; i<NUM_FLOORS; i++) {
            final int floor = i;
            String iStr = Integer.toString(i);
            addKeyBinding(iStr, "key"+iStr, () -> {
                elevatorSystem.addBob(new Bob(floor, floor < NUM_FLOORS-1 ? floor + 1 : floor - 2));
            });
        }

        setBackground(Color.BLACK);
        Timer timer = new Timer(10, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        elevatorSystem.calculate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Use Graphics2D for smoother rendering
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw elevators
        for(int i=0; i<elevatorSystem.elevators.size(); i++) {
            Elevator elevator = elevatorSystem.elevators.get(i);
            drawElevator(elevator, g);
            elevator.assessIsMoving();
        }

        // Draw people
        for(int i=0; i<elevatorSystem.getBobs().size(); i++) {
            Bob bob = elevatorSystem.getBobs().get(i);
            drawBob(bob, elevatorSystem, g);
        }

        for(int i=0; i<NUM_FLOORS; i++) {
            g2d.setColor(Color.white);
            g2d.fillRect(0, FLOOR_HEIGHTS.get(i), getWidth(), FLOOR_BASE_HEIGHT);
        }
    }

    public void drawElevator(Elevator elevator, Graphics g) {
        if(elevator.nextFloor != null) {
            int nextFloorY = FLOOR_HEIGHTS.get(elevator.nextFloor);

            if(elevator.y < nextFloorY) {
                elevator.setY(elevator.y + ELEVATOR_VEL);
            }
            else if(elevator.y > nextFloorY) {
                elevator.setY(elevator.y - ELEVATOR_VEL);
            }
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.GRAY);
        g2d.fillRect(elevator.x-(DOOR_WIDTH + (ELEVATOR_WIDTH - DOOR_WIDTH*2)/2), adjustPosition(elevator.y, ELEVATOR_HEIGHT), ELEVATOR_WIDTH, ELEVATOR_HEIGHT);
        g2d.setColor(elevator.color);
        g2d.fillRect(elevator.x-DOOR_WIDTH, adjustPosition(elevator.y, DOOR_HEIGHT), DOOR_WIDTH, DOOR_HEIGHT);
        g2d.setColor(elevator.color);
        g2d.fillRect(elevator.x, adjustPosition(elevator.y, DOOR_HEIGHT), DOOR_WIDTH, DOOR_HEIGHT);
    }

    public void drawBob(Bob bob, ElevatorSystem elevatorSystem, Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);
        g2d.fillArc(adjustPosition(elevatorSystem.elevators.getFirst().x, (ELEVATOR_WIDTH/2) + BOB_WIDTH + BOB_OFFSET), adjustPosition(FLOOR_HEIGHTS.get(bob.getInitialFloor()), BOB_HEIGHT), BOB_WIDTH, BOB_HEIGHT, 0, 360);
    }

    private void addKeyBinding(String key, String actionName, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(key), actionName);

        getActionMap()
                .put(actionName, new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        action.run();
                    }
                });
    }

    public int adjustPosition(int y, int offset) {
        return y - offset;
    }
}
