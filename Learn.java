class calculator { // it is class
    int a; // it is variable of class , what objects knows

    public int add(int num1, int num2) { // it is method of class   //and joh bhi return karna hai uska type sure you will be take
        int r = num1 + num2; //what object does
        return r;
    }
    
    public String strr(int cost) {
        if (cost >= 10) {
            return "this is my pen";
        }
        else {
            return "Oops you are theif";
        }
    }
}

public class Learn {

    public static void main(String a[]) {

        int num1 = 5;
        int num2 = 10;

        //how do we call add method of class ..........................
        calculator calc = new calculator();
        //class   //reference variavbel  //new keyword  //like object create it is not correct but in future ww w'll talk about..

        int r = calc.add(num1 , num2);

        
        // int result = num1 + num2;

        System.out.println(r);


        calculator obj = new calculator();
        String str = obj.strr(10);
        System.out.println(str);
        

    }
}
