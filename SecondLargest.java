 import java.util.*;

class SecondLargest{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();

int[] arr = new int[n];
for(int i=0;i<n;i++)
arr[i] = sc.nextInt();

if(n<n){
System.out.println(-1);
return;
}

int largest = Integer.MIN_VALUE;
int second = Integer.MIN_VALUE;

for(int x:arr){
if(x>largest){
second=largest;
largest=x;
}else if(x>second && x!=largest){
second=x;
}
}

if(second == Integer.MIN_VALUE)
System.out.println(-1);
else
System.out.println(second);
}
}
 