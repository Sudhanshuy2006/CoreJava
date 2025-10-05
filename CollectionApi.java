// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.HashSet;
// import java.util.Set;

// public class CollectionApi {
//     public static void main(String[] args) {
//         // Collection<Integer> nums = new ArrayList<Integer>(); //collection is used for storing the data and it is an interface and used for object and integer is a method to tell that it is storing the integer value
//         // //and u also want u work with index number so use List interface insted of collection.
//         // nums.add(1);
//         // nums.add(2);
//         // nums.add(3);
//         // nums.add(4);
//         // nums.add(5);

//         Set<Integer> nums = new HashSet <Integer>(); //set is not giving a value in order and it is not storing the duplicate value n simple it is not storing the same value twice.set does not support index number.
//         nums.add(1);
//         nums.add(2);
//         nums.add(3);
//         nums.add(1);
//         nums.add(5);

//         for (int n : nums) {
//             System.out.println(n);
//         }
       
//     }
// }

import java.util.HashMap;
import java.util.Map;

public class CollectionApi {
    public static void main(String[] args) {
       
        Map<String, Integer> Sudent = new HashMap<>();
        Sudent.put("Hero", 1);
        Sudent.put("Rony", 2);
        Sudent.put("Sakib", 3);
        Sudent.put("Hero", 4); //it will replace the value of hero because key is same

        System.out.println(Sudent.keySet()); //it will print the key of the map
        // System.out.println(Sudent.values()); //it will print the value of the map
        // System.out.println(Sudent); //it will print the whole map

        for (String key : Sudent.keySet()) {
            System.out.println(key + " :" + Sudent.get(key));//it will print the key and value of the map
        }
        
    }
}

