import java.util.*;
public class first {

    public static void swap(int[] arr, int i , int j){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]= temp;
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //getting input
        System.out.println("Enter the array size: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the input:");
        int arr[] = new int[n];
        for(int i = 0 ;i<n;i++) {
            arr[i] = sc.nextInt();
        }

        //Every even position / odd index is a valley


//        for(int i = 1 ; i <n-1;i+=2){
//            if(i!=n-1){
//                if(arr[i]<=arr[i-1] && arr[i]<=arr[i+1]){
//                    continue;
//                }else if(arr[i]>=arr[i-1]){
//                    swap(arr,i,i-1);
//                    System.out.println("Swap");
//
//                }else if(arr[i]>=arr[i=1]){
//                    swap(arr,i,i+1);
//                    System.out.println("Swap");
//
//                }
//            }else{
//                if(arr[i]<=arr[i-1] && arr[i]<=arr[i+1]){
//                    continue;
//                }else if(arr[i]>=arr[i-1]){
//                    swap(arr,i,i-1);
//                    System.out.println("Swap");
//                }
//            }
//
//        }

        int flag = 1;
        for(int i = 0 ;i<n-1;i++){
            if(flag==1){

                    if(arr[i]>=arr[i+1]){
                        continue;
                    }else{
                        swap(arr,i,i+1);
                    }
                flag=0;


            }else{

                if(arr[i]<=arr[i+1]){
                    continue;
                }else {
                    swap(arr, i, i + 1);
                }
                flag=1;
            }
        }




//        if(n%2==0 && (arr[n-1]>arr[n-2])){
//            swap(arr,n-1,n-2);
//        }

        for(int i : arr){
            System.out.print(i+" ");
        }


    }
}