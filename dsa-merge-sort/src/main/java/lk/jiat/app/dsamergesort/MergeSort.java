package lk.jiat.app.dsamergesort;

public class MergeSort {
    public static void mergeSort(int[] array, int left, int right){
        if(left < right){
            int mid = (left + right) / 2;

            // sort first and second halves
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);

            // merge the sorted halves
            merge(array, left, mid, right);
        }
    }

    // merge the halves
    public static void merge(int[] array, int left, int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // create temp arrays
        int[] l = new int[n1];
        int[] r = new int[n2];

        // copy data to temp arrays
        for(int i = 0; i < n1; i++){
            l[i] = array[left + i];
        }

        for(int j = 0; j < n2; j++){
            r[j] = array[mid + 1 + j];
        }

        // merge temp arrays
        int i = 0;
        int j = 0;
        int k = left;

        while(i < n1 && j < n2){
            if(l[i] <= r[j]){
                array[k] = l[i];
                i++;

            }else{
                array[k] = r[j];
                j++;
            }

            k++;
        }

        // copy remaining elements of l[]
        while(i < n1){
            array[k] = l[i];
            i++;
            k++;
        }

        // copy remaining elements of r[]
        while (j < n2){
            array[k] = r[j];
            j++;
            k++;
        }
    }

    // utility function to print array
    public static void printArray(int[] array){
        for(int num : array){
            System.out.print(num + " ");
        }
    }
}
