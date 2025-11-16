import java.util.*;
class DeleteValue {
    static class Node { 
        int data; 
        Node next; 
        Node(int d){ data=d; }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        Node head=null, tail=null;

        for(int i=0;i<n;i++){
            Node t=new Node(sc.nextInt());
            if(head==null){ head=tail=t; }
            else{ tail.next=t; tail=t; }
        }

        int x=sc.nextInt();

        if(head.data==x){
            head=head.next;
        } else {
            Node temp=head;
            while(temp.next!=null && temp.next.data!=x){
                temp=temp.next;
            }
            if(temp.next==null){
                System.out.println("Not Found");
                return;
            } else {
                temp.next=temp.next.next;
            }
        }

        Node t=head;
        while(t!=null){
            System.out.print(t.data+" ");
            t=t.next;
        }
    }
}
