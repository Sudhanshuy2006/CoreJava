//this is execute the constructor same class but super() is for super class xeceture for super class..

class A {
    public A() { // it is constructor and when we decalre new obj and print cons print also....
        System.out.println("hero");

    }

}

class B extends A {
    public B() {
        System.out.println("in const manja");
    }
}

public class ThisSuper {
    public static void main(String[] args) {

        B obj = new B();
        System.out.println("heroooooo");
    }
}
