//there are two type fof polymorphism 1.runtime , 2.comipletime
//now we are implement runtime polymorsim..............
class A {
    public void zero() {
        System.out.println("hey bro how are your");
    }
}

class B extends A {
    public void zero() {
        System.out.println("i am fine bro");
    }
}


public class OopsPolymorphism {
    public static void main(String[] args) {
    A obj = new A();
    obj.zero();
        obj =  new B();
        obj.zero();
    }
}
//the same object when behaving with different object is called polymorphism
//here the object is behaving like A and B both
//this is called runtime polymorphism