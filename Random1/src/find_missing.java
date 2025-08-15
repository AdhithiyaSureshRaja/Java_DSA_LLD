import java.util.Scanner;

public class find_missing {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //System.out.println("Enter initial size of array:");
        //int n = sc.nextInt();
        //int arr[] = new int[n];
        //sc.nextLine();
        //int sum = 0;

//        System.out.println("Enter the elements:");
//        for(int i =0;i<n-1;i++){
//            int num = sc.nextInt();
//            sum+=num;
//            arr[i]=num;
//        }
//        n+=1;
//        int sumed = (n*(n-1))/2;
//        System.out.println(sumed +"    "+ sum);
//        System.out.println("Missing num is:"+(sumed-sum));

        int []arr = {1,2,3,4,5,6,7,9};
        int n = arr.length +1;
        int cooked[] = new int[n];
        for(int i = 0;i<n;i++){
            cooked[i] = i+1;

        }

        int temp1 = 0;
        int temp2 =0;
        for(int i = 0;i<arr.length;i++){temp1^=arr[i];}
        for(int i  = 0;i< arr.length;i++){temp2^=cooked[i];}
        System.out.println(temp1 +" "+  temp2);
        System.out.println(temp1^temp2);







    }
}
