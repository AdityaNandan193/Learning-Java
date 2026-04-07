public class array {
    public static void main(String args[]){
        // first way of creating the array

        // int nums[] = {1,2,3,4};
        // // System.out.println(nums[0]);

        // // second way of creating the array

        // int nums2[] = new int[4]; // here two things happened a new array is created with a fixed size of 4 and 
        // // all are initiated with value zero.
        // nums2[0] = 1;
        // nums2[1] = 2 ;
        // nums2[2] = 3 ;
        // nums2[3] = 4;

        // for(int i=0 ; i<4; i++){
        //     System.out.println(nums2[i]);
        // }

        // Multi-dimensional array
        int multi[][] = new int[4][4];   // first square bracket represent rows and second bracket represent columns
        // actually rows means the size of the bigger array i.e its store that much smaller arrya inside it
        // and second represent size of the smaller arryas inside it  

        // LET'S assign random values to our multidimensional array

        for(int i=0; i<4; i++){
            for(int j=0; j<4; j++){
                multi[i][j] = (int)(Math.random() * 10);
            }
        }

        // for(int i=0; i<4; i++){
        //     for(int j=0; j<4; j++){
        //         System.out.print(multi[i][j]);
        //     }
        //     System.out.println();
        // }

        // another way of for loop i.e traversing this multidimensional array

        for(int n[] : multi){
            for(int m : n){
                System.out.print(m);
            }
            System.out.println();
        }

        // so here n declare a complete individual array of the multiple arrays in the bigger array multi
        // then m denotes the individual elements from the n 



    }
}
