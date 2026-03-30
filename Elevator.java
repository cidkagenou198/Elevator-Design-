import java.util.*;

public class Elevator {
    private int id;
    private int currentFloor;
    private ElevatorState state;
    private int maxWeight;
    private int currentWeight;
    private PriorityQueue<Integer> targets;

    public Elevator(int id, int maxWeight) {
        this.id = id;
        this.currentFloor = 0;
        this.state = ElevatorState.IDLE;
        this.maxWeight = maxWeight;
        this.currentWeight = 0;
        this.targets = new PriorityQueue<>();
    }

    public void addTarget(int floor) {
        targets.offer(floor);
    }

    public void step() {
        if (state == ElevatorState.MAINTENANCE) return;

        if (!targets.isEmpty()) {
            int target = targets.peek();

            if (currentFloor < target) {
                currentFloor++;
                state = ElevatorState.MOVING_UP;
            } else if (currentFloor > target) {
                currentFloor--;
                state = ElevatorState.MOVING_DOWN;
            } else {
                targets.poll();
                state = ElevatorState.IDLE;
                System.out.println("Elevator " + id + " reached floor " + currentFloor);
            }
        } else {
            state = ElevatorState.IDLE;
        }
    }

    public boolean isAvailable() {
        return state != ElevatorState.MAINTENANCE;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }
}