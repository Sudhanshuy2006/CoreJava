//NEED OF INTERFACE ........................
// class Shh {
//     public void dev() {
//         System.out.println("hello sir how are u ");
//     }
// }
// public class InterFace {
//     public static void main(String[] args) {
//         Shh obj = new Shh();
//         obj.dev();
//     }
// }



interface S {
    int age = 11;       //by default public static and final
    String area = "Bharat";        //so initialize it here thn works fine.
    void shoo(); //by default public and abstract and we create method without body and implementation in B.
    // jitne method interface me honge sabko implement krna padega class me.
}

class B implements S{         //taking the interface in class B and implementing the method of interface S in class B.

    public void shoo() {
        System.out.println("hello bro");
    }
 }


public class InterFace {
    public static void main(String[] args) {
        S obj;
        obj = new B();
        obj.shoo();
    }
}
