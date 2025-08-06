public abstract class Animal {
    String name = "";
    int age = 0;

    public Animal(String n, int a) {
        name = n;
        age = a;
    }
    
    public abstract void animal_sound();
}
