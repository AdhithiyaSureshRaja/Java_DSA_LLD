import java.util.*;

public class _sort {

    public static void swap(int a , int b , int arr[]){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }


    public static void main(String[] args) {
        int arr[] = {1, 10, 18, 20, 2, 12, 1, 9, 9};
        //bubble_sort(arr);
        //selection_sort(arr,arr.length);
        //merge_sort(arr,0,arr.length-1);
        //quick_sort(arr,0,arr.length-1);
        //insertion_sort(arr);
        //heap_sort(arr);
        bucket_sort(arr);
        for (int j : arr) {
            System.out.print(j + " ");
        }
    }


    public static void bucket_sort(int arr[]){
         int n = arr.length;

         List<Integer>[] buckets = new ArrayList[n];
         for(int i = 0;i<n;i++){
             buckets[i] = new ArrayList<>();
         }
         for(int i = 0;i<n;i++){
             int bi = (int)(n*arr[i]);
             buckets[bi].add(arr[i]);

         }
         for(int i = 0;i<n;i++){
             insertion_sort(buckets[i]);
         }
         int index  = 0;

         for(int i =0;i<n;i++){
             for(int j = 0;j<buckets[i].size();j++){
                 arr[index++] = buckets[i].get(j);
             }
         }



    }

    public static void bubble_sort(int[] arr){
        int n = arr.length;
        for(int  i = 0;i<n;i++){
            for(int j = 0; j<n;j++){
                if(arr[i] < arr[j]){
                    swap(i,j,arr);
                }
            }
        }
    }


    static void heap_helper(int[] arr , int n , int i){
        int largest = i;

        int l= 2*i +1;
        int r = 2*i + 2;

        if(l<n && arr[l]>arr[largest]){
            largest = l;
        }
        if(r<n && arr[r]> arr[largest]){
            largest = r;
        }

        if(largest != i){
            swap(i,largest,arr);
            heap_helper(arr,n,largest);
        }
    }

    public static void heap_sort(int arr[]){
        int n = arr.length;

        for(int i = n/2 - 1;i>=0;i--){
            heap_helper(arr,n,i);
        }

        for(int i = n-1;i>=0;i--){

            swap(0,i,arr);
            heap_helper(arr,i,0);
        }
    }

    public static void insertion_sort(List<Integer> arr){
        int n = arr.size();
        for(int i =1;i<n;i++){
            int key = arr.get(i);
            int j = i -1;

            while((j >= 0) && (key < arr.get(i))){
                arr.set(j+1,arr.get(j)) ;
                j--;
            }
            arr.set(j+1,key);
        }
    }

    public static void insertion_sort(int[] arr){
        int n = arr.length;
        for(int i =1;i<n;i++){
            int key = arr[i];
            int j = i -1;

            while(j>=0 && key<arr[j]){
                    arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }





    static int quick_helper(int[] arr , int low , int high){
        int pivot = arr[high];

        int i =  low -1;

        for(int j = low ; j<=high-1;j++ ){
            if(pivot > arr[j]){
                i++;
                swap(i,j,arr);
            }
        }
        swap(i+1,high,arr);
        return i+1;
    }


    public static void quick(int[] arr , int low , int high){
        if(low<high){
            int part = quick_helper(arr,low,high);
            quick(arr , low , part-1);
            quick(arr,part+1, high);

        }
    }



    static void merge_helper(int[] arr , int low , int mid , int high ){
        int n1 = mid - low + 1;int n2 = high  - mid;

        int L[] = new int[n1];int R[] = new int[n2];

        for(int i = 0;i<n1;i++){L[i] = arr[ low + i];}
        for(int j = 0 ; j<n2 ; j++){R[j] = arr[mid+j+1];}

        int i = 0;int j = 0;int k = low ;

        while(i<n1 && j<n2){arr[k++] = L[i]<=R[j] ? L[i++] : R[j++];}
        while(i<n1){arr[k++] = L[i++];}
        while(j<n2){arr[k++] = R[j++];}

    }


    public static void merge_sort(int[] arr , int low , int high){
        if(low<high){
            int mid = (low+high)/2;
            merge_sort(arr,low,mid);
            merge_sort(arr,mid+1,high);
            merge_helper(arr,low,mid,high);
        }
    }

    public static void selection_sort(int[] arr , int n){
        for(int i = 0;i<n;i++){
            int min = i;
            for(int j = i+1;j<n;j++){
                if(arr[min]>arr[j]){
                    min=j;
                }
            }
            swap( i , min ,arr );
        }
    }



}
