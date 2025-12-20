public class string {
    public static void main(String args[])
    {
       String s="Java Programming";
       System.out.println(s);
       //String methods
       // 1. length()
       int n=s.length();
       System.out.println("length of the string:"+n);
       //2. toUpperCase()
         String s1=s.toUpperCase();
            System.out.println(s1);
        //3. toLowerCase()
          String s2=s.toLowerCase();
            System.out.println(s2);
        //4. charAt()
            char ch=s.charAt(5);
                System.out.println(ch);
        //5. substring()
            String s3=s.substring(5,16);
                System.out.println(s3);
        //6. replace()
            String s4=s.replace('a','e');
                System.out.println(s4);
        //7. trim()
            String s5="   Hello World   ";
                System.out.println(s5.trim());
        //8. concat()
            String s6=s.concat(" is fun");
                System.out.println(s6);
        //9. equals()
            boolean b=s.equals("Java Programming");
                System.out.println(b);
        //10. indexOf()
            int index=s.indexOf('P');
                System.out.println(index);
        //11. split()
            String[] arr=s.split(" ");
            for(int i=0;i<arr.length;i++){
                System.out.println(arr[i]);
            }
        //12. contains()
            boolean c=s.contains("Prog");
                System.out.println(c);
        //13. startsWith()
            boolean d=s.startsWith("Java");
                System.out.println(d);
        //14. endsWith()
            boolean e=s.endsWith("ing");
                System.out.println(e);
        //15. compareTo()
            int cmp=s.compareTo("Java");
                System.out.println(cmp);
        //16. isEmpty()
            boolean f=s.isEmpty();
                System.out.println(f);
    }
}
