public class Day5_Demo {
    Node head;

    public void addNode(int data){
        Node n =new Node(data);
        n.next =head;
        head = n;
    }
    
    public void printList(){
        Node current = head;
        while (current != null) {
            System.out.println(current.data+"->");
            current = current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        Day5_Demo list = new Day5_Demo();
        list.addNode(3);
        list.addNode(2);
        list.addNode(1);
        list.printList();
    }
}
