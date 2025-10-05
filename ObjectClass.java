
class AA {


    String nae;
    int age;

    public String toString() {
        // System.out.println("hello bro");
        return "hello bro";
    }

    public boolean equals(AA obj) {
        if (this.nae == obj.nae && this.age == obj.age) {
            return true;

        }
        else {
            return false;
        }
    }
}



public class ObjectClass {
    public static void main(String[] args) {

        AA obj = new AA();
        obj.nae = "sudhanshu";
        obj.age = 24;

          AA obj1 = new AA();
        obj1.nae = "sudhanshu";
        obj1.age = 242;
        
        boolean res = obj.equals(obj1);
        System.out.println(res);
        
    }
}
