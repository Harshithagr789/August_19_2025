package aug_19_2025;

public class PrimeNum {
	public static void main(String[] args) {
		int n=23;
		int count=0;
		for(int i=2;i<=n;i++){
			if(n%i==0) {
				count++;
			}
		}
		if(count>2) {
			System.out.println("its not prime number:"+n);
		}else {
			System.out.println("its prime number:"+n);
		}
	} 
	

}
