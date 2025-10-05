// public class Stringss {
    

//     public static void main(String[] args) {


//         String name = "hello ";
//         name = name + "sher";
//         System.out.println("yadavji " + name);




//         String s1 = "shera";
//         String s2 = " yara";
//         System.out.println(s1==s2);
        
//     }
// }










//String BUfferssssssssssssssssssssssssssssssssssssssssssssssss.................=> mutable string
public class Stringss {
    

    public static void main(String[] args) {

        StringBuffer sh = new StringBuffer("shera");
        // System.out.println(sh.length());
        // System.out.println(sh.capacity());
        sh.append(" herooo"); //for add on main object example is sh........
        sh.insert(6, "heroooo"); //0 is index places and what we want added it is "heroooo"
        System.out.println(sh);   //after add you will run.....
        
    } 
}
// the difference betwwen StringBUffer and Stringbuilder there is one ...Stringbuilder is not thread safe and StringBufeer it is.















