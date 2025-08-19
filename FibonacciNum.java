package aug_19_2025;

public class FibonacciNum {
	public static int fibNum(int n) {
		if(n<=1) {
		return 1;
		}
		else {
			return (n*(n-1));
		}
	}
public static void main(String[] args) {
	int n=5;
	System.out.println(fibNum(n));
}
}
