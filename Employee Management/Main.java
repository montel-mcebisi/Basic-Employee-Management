public class Main {
    public static void main(String[] args) {
        MontelCapital company = new MontelCapital();
        Employee employee = new Employee("Mcebisi","0675774464675", 23000);
        Employee mcebzozo = new Employee("Cebzito","07965976556", 32756);

        company.addEmployee(employee);
        company.addEmployee(mcebzozo);
        
        company.allEmployees();
    }
}