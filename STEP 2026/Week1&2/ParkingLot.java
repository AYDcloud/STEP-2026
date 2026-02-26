public class ParkingLot {
    private static class Spot {
        String plate;
        long entryTime;
    }

    private final Spot[] table = new Spot[500];

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % table.length;
    }
}
