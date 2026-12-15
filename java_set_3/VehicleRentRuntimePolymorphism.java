class Vehicle {
    double calculateRent(int days) {
        return days * 1000.0;
    }
}

class Car extends Vehicle {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + days * 500.0;
    }
}

class LuxuryCar extends Car {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + days * 1500.0;
    }
}

public class VehicleRentRuntimePolymorphism {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle(),
            new Car(),
            new LuxuryCar()
        };

        int days = 3;
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getClass().getSimpleName()
                    + " rent for " + days + " days = "
                    + vehicle.calculateRent(days));
        }
    }
}
