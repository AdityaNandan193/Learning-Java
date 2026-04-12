public class string {
    public static void main(String args[]){
        String name = "Aditya";
        // so basically string is a class of java and it has become a famous way of declaring string 
        // but in backend it is inititlized like objects only 

        // String name = new String("Aditya") --> so this is what taken place in the background.

        // strings are basically immutable and since name is object of string so this variable is stored
        // in stack but it has reference and string is stored in heap memory 


        name = "Aditya Nandan";
        System.out.println(name);

        String s1 = "Aditya Nandan";
        System.out.println(s1== name); 
        
        
        // so what happened here that for s1 there is Aditya Nandan which is 
        // already available there so it won't make  a new object instead it will create reference to the same 
        // name address only 

        //for name = "Aditya Nandan" so here what happened that string is immutable hence its creates a new object at another memory address
        // and that is given to the name again first it was aditya with some other address and this one is different


        // SO THAT'S HOW STRING IS IMMUTABLE BY THIS THAT WHEN I CHANGE name from ADITYA TO ADITYA NANDAN THEN IT 
        // DOES NOT JUST THE CHANGE THE DATA IN THE VARIABLE name BUT IT MADE A NEW OBJECT AND GAVE THE VARIABLE
        // name a new reference to that address where ADITYA NANDAN IS STORED SO THIS PROVES THAT STRING IS IMMUTABLE

        // NOW LET'S TALK ABOUT STRING BUFFER BELOW , STRING BUFFER IS BASICALLY MUTABLE 

        StringBuffer sb = new StringBuffer("Aditya Nandan");
        System.out.println(sb);
        sb.append(" from patna");
        System.out.println(sb);

        /*
        `StringBuffer` and `StringBuilder` are very similar: both are **mutable** string classes in Java (unlike `String`, which is immutable).

        Main difference:

        1. `StringBuffer` is **thread-safe** (its methods are synchronized).
        2. `StringBuilder` is **not thread-safe** (no synchronization).

        What this means in practice:

        1. Use `StringBuffer` when multiple threads may modify the same object.
        2. Use `StringBuilder` in single-threaded code for better performance (usually faster).

        Quick rule:
        - Single thread: `StringBuilder`
        - Multi-thread shared modification: `StringBuffer`
        */
    }
}
