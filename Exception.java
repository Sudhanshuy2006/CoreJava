//Exception is a class in java which is used to handle the exceptions in java.

public class Exception {
    public static void main(String[] args) {
        
       int i = 20;
       int j = 0;
       try
       {
           j = 10 / i;
           throw new ArithmeticException("Exceptionn is impot"); //throw is used to throw the exception manually.
       }
    
        catch (ArithmeticException e) //the catch only used for the excption case otherewise it will not execute.
        {
            j = 10 / i;
            System.out.println("Exception is occured" + e);
        }

        System.out.println(j);
        System.out.println("hey sher wassup");
    }
}
