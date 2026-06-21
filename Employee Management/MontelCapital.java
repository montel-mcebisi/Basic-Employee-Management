import java.util.ArrayList;

public class MontelCapital {
    private ArrayList<Employee> employees = new ArrayList<>();

    public MontelCapital() {

    }
    public void addEmployee(Employee person) {
        employees.add(person);
    }
    public void deleteEmployee(Employee person) {
        if(employees.contains(person)) {
            employees.remove(person);
        }
    }
    public void allEmployees() {
        for(Employee employee : employees) {
            System.out.println(employee.toString());
        }
    }
}
