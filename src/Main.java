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
  public static void main(String[] args) {
    System.out.println("hello world");
  }
}