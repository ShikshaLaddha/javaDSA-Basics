public class findoccurence {
    public static int first=-1;
    public static int last=-1;

    public static void findOccurence(String str,int idx,char element){
        if(idx==str.length()){
           System.out.println(first);
           System.out.println(last);
           return;
           }
        char currentchar=str.charAt(idx);
        if(currentchar == element){
            if(first==-1){
                first=idx;
            }
            else
            {
                last=idx;
            }
        }
        findOccurence(str, idx+1, element);
    }
    public static void main(String[]args){
    String str1="abaacdaefaah";
    findOccurence(str1, 0, 'a');
    }
}
