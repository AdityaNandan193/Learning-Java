class Mobile{
    String brand;
    int price ;
    static String name;

    // so what happens when we use static keyword then it is shared with all the objects which we made means this instance variable will be 
    // stored at some address in heap memory and all the object will refer to that address only for this variable so any change in one 
    // object will create change in other object too.

    static{
        name = "smartphone";
    }
    // so this is called a static block which is used to give default value to static variables 
    Mobile(){
        brand = " ";
        price = 2000;
    }

    public void show(){
        System.out.println(brand + " : " + price + " : " + name);
    }
    public static void show2(Mobile obj){
        System.out.println("This function is static so it can be called by using directly class name only ");
         System.out.println(obj.brand + " : " + obj.price + " : " + name);
         // so since brand and price is non static instance variable so this is the only way to us them in a static method 
    }
}

public class static_keyword {
    public static void main(){
        // here also that's why static keyword is used because main function is needed for the execution of the program , hence after applying static here no object is needed for the execution of this main function and the problem is solved

        Mobile obj1 = new Mobile();
        Mobile obj2 = new Mobile();

        obj1.brand = "samsung";
        obj1.price = 2000;
        // Mobile.name = "smartphone";

        // yes since the static keyword variable is shared between all the objects hence they are generally called by using class name only.
        obj2.brand =  "Apple";
        obj2.price = 5000;
        
        obj2.show();
        Mobile.show2(obj2);
        


        

        
    }
}
