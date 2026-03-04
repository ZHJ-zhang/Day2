public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println("Hello, World!");
        System.out.println("Hello, World!");
        
        int[] arr=new int[]{10,20,30};
        System.out.println("arr[1]="+arr[1]);

        byte b =1;
        short s = 2;
        int i = 10;
        long l = 2100;
        float f = 1.33f;
        double d = 3.1415;
        char c = 'a';
        boolean bl = true;
        System.out.println("byte b="+b);
        System.out.println("short s="+s);
        System.out.println("int i="+i);
        System.out.println("long l="+l);
        System.out.println("float f="+f);
        System.out.println("double d="+d);
        System.out.println("char c="+c);
        System.out.println("boolean bl="+bl);

        int i1=(int)f;
        System.out.println("int i1="+i1);
        float f1=(float)i;
        System.out.println("float f1="+f1);

        f1 = 30.1f;
        System.out.println("float f1="+f1);
        System.out.println("int i="+i);
        
        byte b1=(byte)l;
        System.out.println("byte b1="+b1);

        String str ="Hello";
        

    }
}
