import java.util.Scanner;

public class Day4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的成绩：");
        float f =sc.nextFloat();
        if (f >= 90) {
            System.out.println("你的成绩等级为A");
        }else if (f < 90 && f >= 80) {
            System.out.println("你的成绩等级为B");
        }else if(f < 80 && f>= 70) {
            System.out.println("你的成绩等级为C");
        }else if (f < 70 && f >= 60) {
            System.out.println("你的成绩等级为D");
        }else if (f < 60 && f >= 0) {
            System.out.println("你的成绩等级为E");
        } else {
            System.out.println("输入无效");
        }

        System.out.println("请输入数字：");
        int i = sc.nextInt();
        switch (i) {
            case 1:
            System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("上班");
                break;
        }

        
       
    }
    int val;
    Day4 next;
        
     public Day4(int val){
         this.val = val;
         this.next =null;   
        }

}
