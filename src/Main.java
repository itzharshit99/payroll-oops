import java.util.ArrayList;

public class Main{



  abstract class Employee{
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



  class FullTimeEmployee extends Employee{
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




  class PartTimeEmployee extends Employee{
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






class PayRollSystem{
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
    System.out.println("hello world");
  }
}