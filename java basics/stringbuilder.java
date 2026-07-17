public class stringbuilder {
    public static void main(String[] args)
    {
        StringBuilder sb =new StringBuilder("shiksha");
        System.out.println(sb);
        //char at index 0
        System.out.println(sb.charAt(0));
        //set char at index 0
        sb.setCharAt(0,'p');
        System.out.println(sb);
        sb.insert(0,'S');
        System.out.println(sb);
        sb.insert(2,'n');
        System.out.println(sb);
        sb.delete(1,3);
        System.out.println(sb);
        sb.append(' ');
        sb.append('L');
        sb.append('a');
        sb.append('d');
        sb.append('d');
        sb.append('h');
        sb.append('a');
        System.out.println(sb);
        System.out.println(sb.length());
    }
}
 