public class Student {
    
    String name = "";
    int marks = 0; //marks = notas

    public Student(String n, int m) {
        name = n;
        marks = m;
    }

    public void show_details() {
        System.out.println("Name of the student is: " + name);
        System.out.println("Marks of the students are: " + marks);
    }
}
