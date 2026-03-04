import java.util.Scanner;

public class Day3 {
    public static void main(String[] args) {
    int i=3;
    int i1=2;
    int a=i++;
    System.out.println("a="+a+",i="+i);
    float f=9.0f;
    float f1=++f;
    System.out.println("f="+f+",f1="+f1);

    Scanner sc = new Scanner(System.in);
    System.out.println("请输入一个整数：");

    int num=sc.nextInt();
    if(num%2==0){
        System.out.println(num+"是偶数");

    }else{
        System.out.println(num+"是奇数");
    }
    
    float num1=sc.nextFloat();
     if(num1%2==0){
        System.out.println(num1+"是偶数");

    }else{
        System.out.println(num1+"是奇数");
    }
    
    System.out.println("请输入你需要判断是否是闰年的年份：");
    int n=sc.nextInt();

    boolean is=(n % 4 ==0 && n % 100 != 0)||(n % 400 ==0);
    if (is) {
        System.out.println(n+"是闰年");
    }else{
        System.out.println(n+"不是闰年");
    }
    
    if (true) {
        System.out.println("我是true");
    }else{
        System.out.println("我是flest");
    }

    }

}
