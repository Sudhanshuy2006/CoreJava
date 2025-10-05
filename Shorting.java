import java.util.ArrayList;
// import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> { //this is second way to short the list by using comparable interface implementing in the class and after that we dont need to create the comparator interface object. and put in the sort method....
    String name;
    int age;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    
    public int compareTo(Student that) {
        if (this.age > that.age)
            return 1;
        else if (this.age < that.age)
            return -1;
        else
            return 0;
    }
}

public class Shorting {
    public static void main(String[] args) {

        Comparator<Student> com = ( j, l) ->{  // in lemda expresion we dont mention the specific type ok    // Comparator is an interface in which we use to sort the                                             // list in our own way
                // if (j.age > l.age)
                //     return 1;
                // else
            //     return -1;
                
            return j.age > l.age?1:-1;    //this is called ternary operator
            

        };

        List<Student> nums = new ArrayList<>();
        nums.add(new Student(23, "Hero"));
        nums.add(new Student(12, "Rony"));
        nums.add(new Student(56, "Sakib"));
        nums.add(new Student(89, "Anik"));
        nums.add(new Student(45, "Sohan"));

        Collections.sort(nums); // it will sort the list in ascending order and
        // Collections.reverse(nums); //it will sort the list in descending order
        for (Student s : nums) {
         System.out.println(s);
      }
       
    }
}
