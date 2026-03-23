package model;


public class Teacher extends Person {
    protected String specialization;

    public Teacher(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }

   
    @Override
    public void displayInfo() {
        System.out.println("Teacher: " + name + " | Specialization: " + specialization);
    }
}
