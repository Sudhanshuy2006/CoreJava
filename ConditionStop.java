public class ConditionStop {
    public static void main(String[] args) {

        // int um = 10; //while loops
        // while (um >=4) {
        //     System.out.println("hello bro");
        //     um++;
        // }

    //     for (int i = 4; i <= 10; i++) {  //for loops 
         
    //         System.out.println("helo sir");
    // }
           
    for (int i = 1; i <=5; i++) {    // in this work actualy fof we use nested forloop and in this we print like calender.
        System.out.println("Day" + i);
        for (int j = 1; j <=9; j++) {
            System.out.println("  " +(j+8)  + "-"+ (j+9));
        }
    }



    }
    
}
