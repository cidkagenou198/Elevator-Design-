public class Main {
    public static void main(String[] args) {
        ElevatorSystem system = new ElevatorSystem(5, 10);

        system.requestElevator(3, Direction.UP);
        system.requestElevator(7, Direction.DOWN);

        system.step(); // simulate one step
    }
}