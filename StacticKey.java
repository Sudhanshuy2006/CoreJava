class brand {
    String brand;
     static String place;     //static varaible call with there class naem not object name ............and share with diff obj
    String name;

    public void add() { //it is intence method not static method we will start static method 
        System.out.println(brand + " : " + place + " : " + name);
    }

    public static void show1(brand obj) {      //humare pass obj ka refernce rehga tabhi hum static main same varaivle pass kar kar sakte h..
        System.out.println(obj.brand + " : " + obj.place + " : " + obj.name);
    }

}

public class StacticKey {
    
    public static void main(String[] args) {

        brand obj1 = new brand();
        brand.place = "shranagar";
        obj1.brand = "bolt";
        obj1.name = "watch";

        brand obj2 = new brand();
        brand.place = "chetaahBaag";
        obj2.brand = "baot"; 
        obj2.name = "earbuds";

        brand.place = "furfurinagar";

        obj1.add();
        obj2.add();

        brand.show1(obj1);
        
    }
}
