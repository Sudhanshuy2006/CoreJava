//Calc clas liya humne and now ab multi lenge and clac ko extend akrenge waha inhertance and extend akra multi main Calc isko hi inhertance and don't need to make class in class o we can make another file class also and bro we don't need to java file also class file se kaam ho jayega when we extend th calc.......and AdvClac sub class hai and Calc super class hai ok and keyword extend hai uski help se hi inheritance ho raha hai.........java do'nt suppor multi inheritance why ?
public class OopsInheritance {
      public static void main(String[] args) {
          AdvCalc obj = new AdvCalc();
          int r1 = obj.add(5, 6);
          int r2 = obj.sub(6, 3);
          int r3 = obj.multi(5, 6);
          int r4 = obj.div(6, 3);


          System.out.println(r1 + " " + r2 + " " +r3 + " " +r4);
      }    
}
