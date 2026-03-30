import java.util.*;

public class ElevatorSystem {
    private Elevator[] elevators;
    private SchedulingStrategy strategy;

    public ElevatorSystem(int numElevators, int maxWeight) {
        elevators = new Elevator[numElevators];
        for (int i = 0; i < numElevators; i++) {
            elevators[i] = new Elevator(i, maxWeight);
        }
        strategy = new NearestElevatorStrategy();
    }

    public void setStrategy(SchedulingStrategy strategy) {
        this.strategy = strategy;
    }

    public void requestElevator(int floor, Direction direction) {
        Request request = new Request(floor, direction);
        Elevator e = strategy.selectElevator(elevators, request);

        if (e != null) {
            e.addTarget(floor);
            System.out.println("Assigned elevator to floor " + floor);
        } else {
            System.out.println("No elevator available");
        }
    }

    public void step() {
        for (Elevator e : elevators) {
            e.step();
        }
    }
}