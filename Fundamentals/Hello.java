class Hello
{
    public static void main(String a[])
    {
        System.out.println("Hello world!");
        System.out.println(3+2);
        System.out.println(7+8);
        int num = 3;
        int num2 = 5; 
        System.out.println("First number is : "+  num);
        System.out.println(num + num2);

        // typecasting 
        int digit = 600;
        byte b = 7;

         b = (byte)digit;
         // this is called typecasting since digit is 6 and it is in range of byte hence
         // we typecast the a in byte now lets see

         // suppose if we keep digit 600 and then typecast into byte then java will do what 
         // that it will do 600 mod 256 because 

        System.out.println(b);
        digit = b;
        System.out.println(digit);

        // if we assign smaller range datatype into bigger then no need to typecast normally

        byte marks = 10;
        byte marks2 = 20;

        int result = marks*marks2;
        System.out.println(result);
        // this is called type promotion 

        
    }
}