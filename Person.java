public class Person {
    String name = "";
    int age = 0;

    public Person(String n, int a) {
        name = n;
        age = a;
    }

    public void show_person_details() {
        System.out.println("Name of the person: " + name);
        System.out.println("Age of the person: " + age);
    }
}
