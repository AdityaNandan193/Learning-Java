/*Definition
Encapsulation is the OOP principle where class variables are hidden from outside code and can be accessed only through controlled methods.

Why it is needed :-

Protects data from invalid updates
Enforces business rules in one place
Makes code easier to maintain and change
Reduces coupling between classes */

class Human{
    private int age;
    private String name;

    public Human(){   
        System.out.println("Constructor is initiated");
        name = "Aditya Nandan";
        age = 24;
    }
    // constructor does not need to have any datatype just one thing is there that constructor name always same as class name
    // now below is the parameterized constructor
    public Human(int age, String name){ // it will only be called when arguements will be passed from main function by creating object
            this.age = age;
            this.name = name;
    }
    // here in definition of constructor age and name are the parameters.

    public void setage(int age){
       this.age = age; 
       // this keyword is basically used to refer the current object 
       // and to differ the instance variable with the local variable.
    }
    public void setname(String name){
        this.name = name;
    }
    public int getage(){
        return age;
    }
    public String getname(){
        return name;
    }
}

public class encapsulation {
   public static void main(String args[]){
    Human obj = new Human();
    Human obj1 = new Human(23, "Abhishek");//here this age and name values are the arguments

    // obj.setage(24);
    // obj.setname("Aditya Nandan");
    System.out.println(obj.getname() + ":" + obj.getage());
    System.out.println(obj1.getname()  + ":" + obj1.getage());
    

    
   }

}
