public class Demo {
public static void main(String[] args) {
    Day4 node1 = new Day4(10);
    Day4 node2 = new Day4(20);
    Day4 node3 = new Day4(30);

    node1.next = node2;
    node2.next = node3;

    Day4 current = node1;
    while (current != null) {
        System.out.println(current.val);
        current = current.next;
    }


}
}
