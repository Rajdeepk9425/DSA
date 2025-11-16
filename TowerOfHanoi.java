import java.util.*;

class TowerOfHanoi{

static void solve(int n,char from,char aux,char to){
if(n==0) return;
solve(n-1,from,to,aux);
System.out.println("Move disk" +n+ "from"+ from + "to"+to);
solve(n-1,aux,from,to);
}
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
solve(sc.nextInt(),'A','B','C');
}
}