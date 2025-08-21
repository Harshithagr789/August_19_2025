package DsaAlgo;

public class BubbleSort {
	static void bubbleSort(int a[]) {
		int n=a.length;
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}
	public static void main(String[] args) {
		int a[]= {2,6,9,4,85,25,75};
		bubbleSort(a);
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
			
		}
	}

}
