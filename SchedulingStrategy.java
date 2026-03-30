
public interface SchedulingStrategy {
    Elevator selectElevator(Elevator[] elevators, Request request);
}
