public class Main {
    public static void main(String[] args) {
        TransportService Park = new TransportService("Park 1", "Astana");
        Commuter commuter = new Commuter("Daniyal", 4, 2);
        Bus first = new Bus(1, 36, 17);
        Bus second = new Bus(2, 50, 1);
        Bus third = new Bus(3, 24, 5);

        if (commuter.getRoute() != first.getNumber() && commuter.getRoute() != second.getNumber() && commuter.getRoute() != third.getNumber()) {
            System.out.println("There is no bus with route " + commuter.getRoute() + " for " + commuter.getName() + ", so he chose route " + commuter.getRes_route() + ".");
            commuter.setRoute(commuter.getRes_route());
        }
        if (commuter.getRoute() == first.getNumber()) {
            first.enter();
            System.out.println("Commuter "+ commuter.getName() + " entered bus with the first route.\n");
        } else if (commuter.getRoute() == second.getNumber()) {
            second.enter();
            System.out.println("Commuter "+ commuter.getName() + " entered bus with the second route.\n");
        } else if (commuter.getRoute() == third.getNumber()) {
            third.enter();
            System.out.println("Commuter "+ commuter.getName() + " entered bus with the third route.\n");
        }

        Park.info(first,second,third);
    }
}

class Bus {
    private final int number;
    private final int capacity;
    private int free;

    public Bus(int number, int capacity, int free) {
        this.number = number;
        this.capacity = capacity;
        this.free = free;
    }

    public int getNumber() {
        return number;
    }

    public void enter() {
        this.free = free - 1;
    }

    public int getOccupied() {
        return capacity - free;
    }

    public int getCapacity() { return capacity;}
    public int getFree() { return free; }

    public boolean isAvailable() {
        return this.free != 0;
    }
}

class Commuter {
    private final String name;
    private int route;
    private final int res_route;

    public Commuter(String name, int route, int res_route) {
        this.name = name;
        this.route = route;
        this.res_route = res_route;
    }

    public int getRoute() {
        return route;
    }

    public String getName() {
        return name;
    }

    public int getRes_route() {
        return this.res_route;
    }

    public void setRoute(int route) {
        this.route = route;
    }
}

class TransportService {
    private final String name;
    private final String city;

    public TransportService(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public void info(Bus first, Bus second, Bus third) {
        String buses = "";
        if (first.isAvailable()) {
            buses = buses + "Bus 001";
        }
        if (second.isAvailable()) {
            buses = buses + " Bus 002";
        }
        if (third.isAvailable()) {
            buses = buses + " Bus 003";
        }
        if (buses.isEmpty()) {buses = buses + "No available buses";}

        String Info1 = "Bus 001 | Capacity: " + first.getCapacity() + "\nAvailable seats: " + first.getFree() +
                "\nOccupied: " + first.getOccupied() + "\n\n";
        String Info2 = "Bus 002 | Capacity: " + second.getCapacity() + "\nAvailable seats: " + second.getFree() +
                "\nOccupied: " + second.getOccupied() + "\n\n";
        String Info3 = "Bus 003 | Capacity: " + third.getCapacity() + "\nAvailable seats: " + third.getFree() +
                "\nOccupied: " + third.getOccupied() + "\n\n";
        System.out.println(this.name + " | INFO\nCity: "+this.city+"\nAvailable: " + buses + "\n\n" + Info1 + Info2 + Info3);
    }
}
