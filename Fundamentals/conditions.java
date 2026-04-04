public class conditions{
    public static void main(String args[]){
        int x = 9;
        int y = 10;
        int z = 6;

        // we have to print the greatest of these three;
       
       if(x>y && x>z){
        System.out.println("x is greatest" );
       }
       else if(y>x && y>z){
        System.out.println("y is greatest");
       }
       else if(z>x && z>y){
        System.out.println("z is greatest");
       }

       // Ternary operators

       // ?: --> question marks ask whether true then execute 
       // statement written after it or if false execute statement written after :

       int num = 4;
       int result = 0;

       result = (num%2==0) ? 10 : 20;
       System.out.println(result);

       // Switch- case statement

       int n = 1;
       switch(n){
            case 1:
            System.out.println("Monday");
            break;
            case 2:
            System.out.println("Tuesday");
            break;
            case 3:
            System.out.println("Wednesday");
            break;
            case 4:
            System.out.println("Thursday");
            break;
            case 5:
            System.out.println("Friday");
            break;
            case 6:
            System.out.println("Saturday");
            break;
            case 7:
            System.out.println("Sunday");
            break;
            default:
                System.out.println("Invalid day number");

       }

    }
}