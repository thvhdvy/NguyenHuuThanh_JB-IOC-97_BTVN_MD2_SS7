package bt01;

public class Student {
    public String id;
    public String name;
    public Course course;

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course.title);
    }
}
