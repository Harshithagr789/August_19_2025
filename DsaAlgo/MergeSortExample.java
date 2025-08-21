package DsaAlgo;

public class MergeSortExample {
	static void mergeSort(int a[], int left, int right) {
		if (left >= right)
			return;
		int mid = (left + right) / 2;
		mergeSort(a, left, mid);
		mergeSort(a, mid + 1, right);
		int[] temp = new int[right - left + 1];
		int i = left;
		int j = mid + 1;
		int k = 0;
		while (i <= mid && j <= right)
			temp[k++] = (a[i] < a[j] ? a[i++] : a[j++]);
		while (i <= mid)
			temp[k++] = a[i++];
		while (j <= right)
			temp[k++] = a[j++];
		for (i = 0; i < temp.length; i++)
			a[left + i] = temp[i];

	}

	public static void main(String[] args) {
		int a[] = { 2, 53, 64, 8, 4, 246, 87 };
		mergeSort(a, 0, a.length - 1);
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}

}
