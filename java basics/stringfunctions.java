public class stringfunctions {
    public static void main(String[] args){
        //concatination
        String name1="shiksha";
        String name2="Laddha";
        String Fullname = name1+" "+name2;
        System.out.println(Fullname);
        //length of the string
        System.out.println(Fullname.length());
        //charAt
        for(int i=0;i<Fullname.length();i++){
            System.out.println(Fullname.charAt(i));
        }
        //compare
    String namee1="Shiksha";
    String namee2 ="Shiksha";
        //s1>s2:+ve
        //s2>s1:-ve
        //s2=s2:0
    if(namee1.compareTo(namee2)==0){
        System.out.println("Both strings are equal");
    }
    else{
        System.out.println("Strings are not equal");
    }
    //substring
    String sentence="this is Shiksha Laddha";
    String name= sentence.substring(8,15);
    String namee= sentence.substring(16);
    System.out.println(name);
    System.out.println(namee);
    }
}
