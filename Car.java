public class Car extends Vehicle {
   
   String color = "";
   int tyres = 0;

   public Car(int c, int m, String col, int ty) {
    super(c, m);
    color = col;
    tyres = ty;

   }

   public void show_car_details() {
    System.out.println("I'm a car!");
    System.out.println("The color of car is: " + color);
    System.out.println("The number of tyres in car is: " + tyres);
   }
}
