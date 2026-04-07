class Students{
    String name;
    int marks;
    int roll;
}
public class Array_of_object {
  public static void main(String args[]){
    Students s1 = new Students();
    s1.name = "Aditya";
    s1.marks = 40;
    s1.roll = 20;

    Students s2 = new Students();
    s2.name = "joshi";
    s2.marks = 50;
    s2.roll = 11;

    Students s3 = new Students();
    s3.name = "Agarwal";
    s3.marks = 60;
    s3.roll = 17;

    Students children[] = new Students[3];
    children[0] = s1;
    children[1] = s2;
    children[2] = s3;

    // for(int i=0; i<children.length; i++){
    //     System.out.println("Student "+ i + " record :-");
    //     System.out.println("name: " + children[i].name);
    //     System.out.println("marks: "+ children[i].marks);
    //     System.out.println("roll: "+ children[i].roll);
    // }

    // enhanced for loop also known for each loop
    int count = 0;
    for(Students stud : children){
         System.out.println("Student " + count + " record :-");
        System.out.println("name: " + stud.name);
        System.out.println("marks: "+ stud.marks);
        System.out.println("roll: "+ stud.roll);
        count++;
    }
  }   
}
