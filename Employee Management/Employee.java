public class Employee {
    private String name;
    private String ID;
    private double salary;

    public Employee(String name, String ID, double salary) {
        this.name = name;
        this.ID = ID;
        this.salary = salary;
    }
    public void setName(String word) {
        this.name = word;
    }
    public void setID(String identity) {
        this.ID = identity;
    }
    public void setSalary(double money) {
        this.salary = money;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                "\nID: " + ID +
                "\nSalary: " + salary + "\n";

    }
    
}