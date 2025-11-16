import java.util.*;

class BubbleSort{
public static void main(String args[]){
System.out.println("Enter Element ");
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
System.out.println("Enter Element ");

for(int i=0;i<n;i++)
arr[i]=sc.nextInt();

for(int i=0;i<n-1;i++)
for(int j=0 ; j<n-1-i ; j++)
if(arr[j]>arr[j+1]){
int t = arr[j];
arr[j]=arr[j+1];
arr[j+1]=t;
}
for(int x:arr)
System.out.println(x+" ");
}
}                           

