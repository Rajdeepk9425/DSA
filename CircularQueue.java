import java.util.*;
class CircularQueue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        int q[] = new int[n];
        int front=0, rear=0, size=0;

        sc.nextLine(); 

        while(true){
            String cmd = sc.nextLine();
            if(cmd.equals("STOP")) break;

            if(cmd.startsWith("ENQUEUE")){
                int val = Integer.parseInt(cmd.split(" ")[1]);
                if(size<n){
                    q[rear]=val;
                    rear=(rear+1)%n;
                    size++;
                }
            }
            else if(cmd.equals("DEQUEUE")){
                if(size>0){
                    front=(front+1)%n;
                    size--;
                }
            }
            else if(cmd.equals("DISPLAY")){
                for(int i=0;i<size;i++){
                    System.out.print(q[(front+i)%n]+" ");
                }
                System.out.println();
            }
        }
    }
}
