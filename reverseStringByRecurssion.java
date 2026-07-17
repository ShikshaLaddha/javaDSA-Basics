public class reverseStringByRecurssion {
public static void reversestring(String str,int idx){
    if(idx==0){
        System.out.print(str.charAt(idx));
        return;
    }
System.out.print(str.charAt(idx));
reversestring(str, idx-1);
}
public static void main(String[] args){
    String str="shiksha laddha";
    reversestring(str, str.length()-1);
}
}
