import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.Arrays;

public class StreamApi {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3, 4, 5, 2, 4, 6, 7, 8, 9);

        Stream<Integer> s1 = nums.stream(); //it will convert the list into stream
        // s1.forEach(n -> System.out.println(n)); //and Stream is used only for the one time use and it is never effect the original list;
        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0); //it will filter the even number from the list
        Stream<Integer> s3 =  s2.map(n-> n*2); //it will multiply the even number by 2
        s3.forEach(n -> System.out.println(n)); //it will print the even number from the list












        //  for(int i=0 ; i<nums.size(); i++){
        //         System.out.println(nums.get(i));
        //  }

        //     for (int n : nums) {
        //     System.out.println(n);
        //    }








        // Consumer<Integer> con = (n) ->     //it is a very easy way to print the list and consumer is an interface and it is mainly used for the for each loop.
        //  {
        //      System.out.println(n);
        //  };
        //  nums.forEach(con); 

        // 👇👇🏼
       //we can also write the above code in a single line like this👇👇🏼
        //  nums.forEach((n) -> System.out.println(n)); //this is called so that reason we dont use the consumer interface object
         //we can also write the above code in a single line like this 👇👇🏼
        // nums.forEach(n -> System.out.println(n)); //this is called lambda expression and it is easier way to print the list
    }
}
