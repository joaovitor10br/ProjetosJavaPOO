public class GrandChild extends Child {
    String gender = "";

    public GrandChild(String n, String g, int a) {
        super(n, a);
        gender = g;
    }

    public void show_gender() {
        System.out.println("Gender is: " + gender);
    }
}
