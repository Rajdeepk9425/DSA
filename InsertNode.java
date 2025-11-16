import java.util.*;
class InsertNode {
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

        int pos=sc.nextInt();
        int val=sc.nextInt();

        Node newNode=new Node(val);

        if(pos==1){
            newNode.next=head;
            head=newNode;
        } else {
            Node temp=head;
            for(int i=1;i<pos-1 && temp!=null;i++)
                temp=temp.next;

            if(temp!=null){
                newNode.next=temp.next;
                temp.next=newNode;
            }
        }

        Node t=head;
        while(t!=null){
            System.out.print(t.data+" ");
            t=t.next;
        }
    }
}
