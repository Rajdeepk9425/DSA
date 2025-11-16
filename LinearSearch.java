import java.util.*;

class LinearSearch{
	public static void main(String args[]){
		System.out.println("Enter No. Of Element ");

Scanner sc = new Scanner(System.in) ;
int n = sc.nextInt();
int[] arr = new int[n];
		System.out.println("Enter Element ");

for(int i=0;i<n;i++)
arr[i]=sc.nextInt();

	System.out.println("Enter Element to Search ");
		int key = sc.nextInt();
		int pos =-1;

for(int i=0;i<n;i++){
	if(arr[i] == key){
	pos=i+1;
	break;
}
}

if(pos == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at position: " + pos);
        sc.close();
}
}