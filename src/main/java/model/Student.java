package model;

public class Student extends Person {
    protected String email;
    protected int age;

    public Student(int id, String name, String email, int age) {
        super(id, name);
        this.email = email;
        this.age = age;
    }

    public String getEmail() { return email; }
    public int getAge() { return age; }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + name + " | Email: " + email);
    }
}
