import java.util.ArrayList;

public class Main{



  static abstract class Employee{
    private String name;//access-modifiers
    private int id; // access-modifires

    // constructor
    public Employee(String name,int id){
      this.name = name;
      this.id = id;
    }

    // getter and setter methods -- encapsulation
    public String getName(){
      return name;
    }
    public int getId(){
      return id;
    }
    // abstract method
    public abstract double calculateSalary();

    @Override
    public String toString(){
      return "Employee[name"+name+",id="+id+",Salary="+calculateSalary()+"]";
    }
  }



  static class FullTimeEmployee extends Employee{
    private double monthlySalary;
    //used inheritance here from Employee class
    public FullTimeEmployee(String name,int id,double monthlySalary){
      //using super method so that to inherit parent class constructor var
      super(name,id);
      this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary(){
      return monthlySalary;
    }
  }




  static class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;
    public PartTimeEmployee(String name,int id,int hoursWorked,double hourlyRate){
      super(name,id);
      this.hoursWorked=hoursWorked;
      this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary(){
      return hoursWorked*hourlyRate;
    }
  }






static class PayRollSystem{
  private ArrayList<Employee> employeeList;
  
  public PayRollSystem(){
    employeeList = new ArrayList<>();
  }
  public void addEmployee(Employee employee){
    employeeList.add(employee);
  }
  public void removeEmployee(int id){
    Employee employeeToremove = null;
    for(Employee employee:employeeList){
      if(employee.getId() == id){
        employeeToremove = employee;
        break;
      }
    }
    if(employeeToremove!=null){
      employeeList.remove(employeeToremove);
    }

  }
  public void displayEmployees() {
    for (Employee employee : employeeList) {
        System.out.println(employee);
    }
}
}

  public static void main(String[] args) {
    PayRollSystem payrollsystem = new PayRollSystem(); //  this is payrollsystem object
    FullTimeEmployee emp1 = new FullTimeEmployee("harshit", 1, 100000);
    PartTimeEmployee emp2 = new PartTimeEmployee("hardik", 2, 10, 100);
    payrollsystem.addEmployee(emp1);
    payrollsystem.addEmployee(emp2);

    System.out.println("initial employee details:");
    payrollsystem.displayEmployees();
    System.out.println("removing employee");
    payrollsystem.removeEmployee(2);
    System.out.println("remaining employee details");
    payrollsystem.displayEmployees();

  }
}