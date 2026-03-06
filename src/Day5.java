import java.util.Scanner;

public class Day5 {
public static void main(String[] args) {
    int sun=0;
    for(int i=1; i <= 9;i++){
        for(int y = i;y<=9;y++){
            sun = i * y;
            System.out.println(i+"*"+y+"="+sun);
        }
        System.out.println();
    }

    System.out.println("计算1到1000的整数和");
    int w = 0;
    while (sun <= 1000) {
        w=w+sun;
        ++sun;
    }
    System.out.println("计算1到1000的整数和为"+w);

    System.out.println("猜数字游戏");
    Scanner sc = new Scanner(System.in);
    System.out.println("请出题者在0~100中现在需要猜的数字d");
    int d = sc.nextInt(); 
    System.out.println("请猜题者输入猜的数字o");
    int o = sc.nextInt();
    
    do {
        
        if(o < d){
            System.out.println("恭喜你！你猜错了,小了");
             System.out.println("请猜题者再次输入猜的数字o");
            int f = sc.nextInt();
            o = f;
        }else{
            System.out.println("恭喜你！你猜错了,大了");
             System.out.println("请猜题者再次输入猜的数字o");
            int f = sc.nextInt();
            o = f;
        }
    } while (o!=d);
     System.out.println("哦不，我灰太狼还会再回来的");

}
}
