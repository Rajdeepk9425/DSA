import java.util.*;

class BinarySearch{
public static void main (String args[]){
System.out.println("Enter No. Of Element ");
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();

int[] arr = new int[n];
System.out.println("Enter Element ");

for(int i=0;i<n;i++)
arr[i]=sc.nextInt();

System.out.println("Enter Element to Search ");
int key = sc.nextInt();

int l=0 , r=n-1 , pos=-1;

while( l<= r){
int mid=(l+r)/2;

if(arr[mid]==key){
pos=mid+1;
break;
}else if(arr[mid]<key){
l=mid+1;
}
else
r=mid-1;
}
System.out.println("Element found at "+pos);
}
}