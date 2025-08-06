public class Vehicle {

    int cost = 0; //cost = custo
    int mileage = 0; //mileage = quilometragem


    public Vehicle(int c, int m) {
        cost = c;
        mileage = m;
    }

    public void show_vehicle_details() {
        System.out.println("I'm a vehicle!");
        System.out.println("Cost of the vehicle is: " + cost);
        System.out.println("Mileage of the vehicle is: " + mileage);
    }
}
