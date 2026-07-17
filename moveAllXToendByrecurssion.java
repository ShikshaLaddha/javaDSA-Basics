public class moveAllXToendByrecurssion {
    public static void MoveXtoItsEnd(String str,int idx,int count,String new_string){
        if(idx==str.length()){
            for(int i=1;i<=count;i++){
            new_string+='x';
            }
            System.out.println(new_string);
            return;
        }
        if(str.charAt(idx)=='x'){
            count++;
            MoveXtoItsEnd(str,idx+1,count,new_string);
        }
        else{
           new_string+=str.charAt(idx);
           MoveXtoItsEnd(str,idx+1,count,new_string);
        }
    }
    public static void main(String[]args){
        String str="axbcxxd";
        MoveXtoItsEnd(str,0,0,"");
    }
}
