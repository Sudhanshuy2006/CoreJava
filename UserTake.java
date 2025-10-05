// import java.io.BufferedReader; //how to take user input in java from the user.....
import java.io.IOException;
import java.io.InputStreamReader;
// import java.nio.Buffer;
import java.util.Scanner;

public class UserTake {
    public static void main(String[] args) throws IOException{
        System.out.println("Enter a valid number");
        //    BufferedReader bf = new BufferedReader(new java.io.InputStreamReader(System.in));
        Scanner sc = new Scanner(System.in);   //THIS IS THE EASY WAY TO TAKE INPUT FROM THE USER.
         int num = sc.nextInt();
    //    int num = Integer.parseInt(bf.readLine());
       System.out.println("The number you entered is: " + num);
         
    //    bf.close(); //closing the buffer reader object.beacuse Buuffer is a resource it should be closed after use.
    }
}

