public class NearestElevatorStrategy implements SchedulingStrategy {

    @Override
    public Elevator selectElevator(Elevator[] elevators, Request request) {
        Elevator best = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator e : elevators) {
            if (!e.isAvailable()) continue;

            int distance = Math.abs(e.getCurrentFloor() - request.floor);
            if (distance < minDistance) {
                minDistance = distance;
                best = e;
            }
        }
        return best;
    }
}