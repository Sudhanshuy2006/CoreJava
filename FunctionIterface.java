@FunctionalInterface
interface A {
    void show(); // functional interface me sirf ek hi abstract method hota hai.
    // void display(); //if we add one more method then it will give error.
}

public class FunctionIterface {
    public static void main(String[] args) {
        A obj = ()->   //lambda expression and it is used to provide the implementation of the abstract method of functional interface.and it is used to implement the method of functional interface.and it is used to reduce the code.
         {
        System.out.println("hello bro");
    };
        obj.show();
    }   

}
