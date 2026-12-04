
import java.util.concurrent.CountDownLatch;

class BusReservation {
    private boolean[] seats = new boolean[2];

    public boolean bookWithoutSynchronization(int seatNumber) {
        int index = seatNumber - 1;

        if (!seats[index]) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }

            seats[index] = true;
            System.out.println(Thread.currentThread().getName()
                    + " successfully booked seat " + seatNumber);
            return true;
        }

        System.out.println(Thread.currentThread().getName()
                + ": Seat " + seatNumber + " is already booked.");
        return false;
    }

    public synchronized boolean bookWithSynchronization(int seatNumber) {
        int index = seatNumber - 1;

        if (!seats[index]) {
            seats[index] = true;
            System.out.println(Thread.currentThread().getName()
                    + " successfully booked seat " + seatNumber);
            return true;
        }

        System.out.println(Thread.currentThread().getName()
                + ": Seat " + seatNumber + " is already booked.");
        return false;
    }

    public void reset() {
        for (int i = 0; i < seats.length; i++) {
            seats[i] = false;
        }
    }

    public void displaySeats() {
        System.out.println("Seat Status:");

        for (int i = 0; i < seats.length; i++) {
            System.out.println("Seat " + (i + 1) + ": "
                    + (seats[i] ? "BOOKED" : "AVAILABLE"));
        }
    }
}

public class BusReservationSystem {

    public static void runTest(BusReservation bus,
                               boolean synchronizedBooking)
            throws InterruptedException {

        CountDownLatch start = new CountDownLatch(1);

        Runnable task = () -> {
            try {
                start.await();

                if (synchronizedBooking) {
                    bus.bookWithSynchronization(1);
                } else {
                    bus.bookWithoutSynchronization(1);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread customer1 = new Thread(task, "Customer 1");
        Thread customer2 = new Thread(task, "Customer 2");

        customer1.start();
        customer2.start();

        start.countDown();

        customer1.join();
        customer2.join();

        bus.displaySeats();
    }

    public static void main(String[] args)
            throws InterruptedException {

        BusReservation bus = new BusReservation();

        System.out.println("WITHOUT SYNCHRONIZATION");
        runTest(bus, false);

        bus.reset();

        System.out.println("\nWITH SYNCHRONIZATION");
        runTest(bus, true);
    }
}
