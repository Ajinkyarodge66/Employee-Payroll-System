import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
abstract class Employee{
    private String name;
    private int id;
// Constructor
    public Employee(String name,int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public abstract double calculateSalary();


    @Override
    public String toString(){
        return "Employee [name="+name+",id="+id+",ssalary="+calculateSalary()+"]";
    }
}

class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary){
       super(name, id);
       this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary(){
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee{

    private int hourWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hourWorked,double hourlyRate) {
        super(name, id); //value assign hogayi
        this.hourWorked = hourWorked;
        this.hourlyRate=hourlyRate;
    }
    @Override
    public double calculateSalary(){
        return hourWorked*hourlyRate;
    }
}


class PayrollSystem{
    private ArrayList<Employee>employeeList; //data structure and arraylist

    public PayrollSystem(){
        employeeList = new ArrayList<>();
    }
    public void addEmployee(Employee employee){
        employeeList.add(employee);
    }
    public void removeEmployee(int id){
        Employee employeeToRemove = null;
        for(Employee employee : employeeList){//int i=0;i<n;i++
            if(employee.getId()==id) {
                employeeToRemove = employee;
                break;


            }

        }
        if (employeeToRemove != null){
            employeeList.remove(employeeToRemove);
        }
    }
    public void displayEmployee(){
        for (Employee employee:employeeList){
            System.out.println(employee);
        }
    }
}

public class Main {
    public static void main(String[] args) {
       PayrollSystem payrollSystem = new PayrollSystem();
       FullTimeEmployee emp1 = new FullTimeEmployee("Ajinkya",1, 7000.0);
       PartTimeEmployee emp2 = new PartTimeEmployee("Arya",2,40,100);

       payrollSystem.addEmployee(emp1);
       payrollSystem.addEmployee(emp2);
        System.out.println("Initial Employee Details: ");
        payrollSystem.displayEmployee();
        System.out.println("Removing Employees");
        payrollSystem.removeEmployee(2);
        System.out.println("Remaining Employee Details: ");
        payrollSystem.displayEmployee();


        }
    }
