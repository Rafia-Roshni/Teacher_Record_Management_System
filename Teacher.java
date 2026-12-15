package model;

public class Teacher extends Person {
    private static final long serialVersionUID = 1L;

    private String department;
    private String designation;
    private double salary;

    public Teacher(int id, String name, String department, String designation, double salary) {
        super(id, name);
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String getRoleDetails() {
        return department + " - " + designation;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Dept: %s | Role: %s | Salary: %.2f",
                id, name, department, designation, salary);
    }
}
