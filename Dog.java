public class Dog extends Animal {
    String color = "";

    public Dog(String n, String c, int a) {
        super(n, a);
        color = c;
    }

    public void show_dog_info() {
        System.out.println("Dog's name: " + name);
        System.out.println("Dog's color: " + color);
        System.out.println("Dog's age: " + age);
    }

    public void animal_sound() {
        System.out.println("The dog is barking");
    }
}
