public class removeduplicates {
    public static boolean[] map=new boolean[26];
    public static void removeduplicates(String str,int idx,String new_string){  
        if(idx==str.length()){
            System.out.println(new_string);
            return;
        }
        char currchar=str.charAt(idx);
        if(map[currchar-'a']==true){
            removeduplicates(str, idx+1, new_string);
        }
        else{
            new_string+=currchar;
            map[currchar-'a']=true;
            removeduplicates(str, idx+1, new_string);
        }
    }
    public static void main(String[]args){
        String str="abbcda";
        removeduplicates(str,0,"");
    }
}
