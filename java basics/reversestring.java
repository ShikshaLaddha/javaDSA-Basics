public class reversestring {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("hello");
        for(int i=0;i<sb.length()/2;i++)
        {
            int front=i;
            int end=sb.length()-1-i;
            char frontchar=sb.charAt(front);
            char endchar=sb.charAt(end);
            sb.setCharAt(end, frontchar);
            sb.setCharAt(front, endchar);
        }
        System.out.println(sb);
    }
}
