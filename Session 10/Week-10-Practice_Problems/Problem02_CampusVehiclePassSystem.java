import java.util.HashMap;
import java.util.Map;

public class Problem02_CampusVehiclePassSystem {
    interface Chargeable {
        String bookChargingBay();
    }

    static abstract class Vehicle {
        private final String passNumber;
        private final String owner;

        protected Vehicle(String passNumber, String owner) {
            this.passNumber = passNumber;
            this.owner = owner;
        }

        public String getPassNumber() {
            return passNumber;
        }

        public String getOwner() {
            return owner;
        }

        public abstract int calculatePassFee();

        public abstract String getType();
    }

    static class Bike extends Vehicle {
        public Bike(String passNumber, String owner) {
            super(passNumber, owner);
        }

        @Override
        public int calculatePassFee() {
            return 300;
        }

        @Override
        public String getType() {
            return "Bike";
        }
    }

    static class Car extends Vehicle {
        public Car(String passNumber, String owner) {
            super(passNumber, owner);
        }

        @Override
        public int calculatePassFee() {
            return 1000;
        }

        @Override
        public String getType() {
            return "Car";
        }
    }

    static class EBike extends Bike implements Chargeable {
        public EBike(String passNumber, String owner) {
            super(passNumber, owner);
        }

        @Override
        public String getType() {
            return "EBike";
        }

        @Override
        public String bookChargingBay() {
            return getPassNumber() + " charging bay allotted";
        }
    }

    static class ECar extends Car implements Chargeable {
        public ECar(String passNumber, String owner) {
            super(passNumber, owner);
        }

        @Override
        public String getType() {
            return "ECar";
        }

        @Override
        public String bookChargingBay() {
            return getPassNumber() + " charging bay allotted";
        }
    }

    static class PassSystem {
        private final Map<String, Vehicle> vehicles = new HashMap<>();

        public void register(Vehicle vehicle) {
            String passNumber = vehicle.getPassNumber();

            if (vehicles.containsKey(passNumber)) {
                System.out.println(
                        passNumber + " rejected: duplicate pass");
                return;
            }

            vehicles.put(passNumber, vehicle);

            System.out.printf(
                    "%s (%s) pass fee %d%n",
                    passNumber,
                    vehicle.getType(),
                    vehicle.calculatePassFee());
        }

        public void charge(String passNumber) {
            Vehicle vehicle = vehicles.get(passNumber);

            if (vehicle == null) {
                System.out.println("Vehicle not found");
            } else if (vehicle instanceof Chargeable) {
                Chargeable chargeable = (Chargeable) vehicle;
                System.out.println(chargeable.bookChargingBay());
            } else {
                System.out.println(
                        passNumber + " rejected: charging unsupported");
            }
        }
    }

    public static void main(String[] args) {
        PassSystem system = new PassSystem();

        system.register(new Bike("KA01", "Asha"));
        system.register(new ECar("KA02", "Ravi"));

        system.charge("KA02");
        system.charge("KA01");
    }
}