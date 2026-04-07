class Calculator{

    int num = 5; // it is called instance variable and it gets stored in the heap memory 
    public int add(int a, int b){
            return a+b;
    }
    public int add(int a, int b, int c){
        return a+b+c;
    }
    // and these instance methods are also stored in the heap memory only .

    // so here it is called method overloading.
}
public class method_overloading {
    public static void main(String args[])
    {
        Calculator obj = new Calculator();
        System.out.println("addition of two numbers is: " + obj.add(4,5));
        System.out.println("addtion of three numbers is: " + obj.add(3,4,5));

        Calculator obj1 = new Calculator();
        System.out.println(obj.num);
        System.out.println(obj1.num);

        obj.num = 2;
        System.out.println(obj.num);
        System.out.println(obj1.num);
        
        // since as we know that these two instances obj and obj1 are reference to the object 
        // which are created at two different addresses in the heap memory and this obj and obj1 is
        // created in stack memory only so when we chance using only one object then one reference 
        // will change only in heap memory that's why second object is still showing the original 
        // num only 
        
    }   
}

// whether it is a instance variable or instance method it will get stored in the heap memory only and
// the local variables are get stored in the stack memory only 
// and obj is known as reference variable because in stack it is stored as obj but it stores the reference(address to the instances)
// which links the objects to its instances in the heap for eg. the instance variable num and instance method called num
// that's for each new reference variable there is a new storage in the heap

// one more thing add() will be stored in heap but just the definition main area it will cover in stack memory only 
// like it's local variable n1 and n2 are stored in the stack memory only 
