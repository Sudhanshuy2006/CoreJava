class Human {

    private int age ;
    private String Name ;

    public int getAge() {              //we they call getter and setters....

        return age;
    }

    public void SetAge(int a) {
        age = a;
        // this.age=age     //ye current object ko batata hai hai ...
    }

    public String getName() {
        return Name;

    }
     
    public void SetName(String n) {
        Name = n;
    }

}

public class OopsEncap {

    public static void main(String[] args) {

        Human obj = new Human();
        obj.SetAge(5);
        obj.SetName("Hero");      //is method se hum value asign karenge 
        System.out.println(obj.getAge() + " : " + obj.getName() );      //iss method se hum execute karenge

    }

}
