package DsaAlgo;

public class SelectionSort {
	static void selectionSort(int a[]) {
		for (int i = 0; i < a.length - 1; i++) {
			int min = i;

			for (int j = i + 1; j < a.length; j++) {
				if (a[j] > a[min])
					min = j;
				int temp = a[i];
				a[i] = a[min];
				a[min] = temp;
			}
		}

	}

	public static void main(String[] args) {
		int a[] = { 23,64,12,34,75 };
		selectionSort(a);
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i] + " ");
		}
	}

}
