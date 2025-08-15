import javax.sound.midi.Soundbank;
import java.util.*;
public class second {


//    public static void swap(int[] arr, int i , int j){
//        int temp = arr[i];
//        arr[i]=arr[j];
//        arr[j]= temp;
//    }
//
//
//    public static boolean hasnum(int[] arr,int num){
//        for(int i = 0 ;i<arr.length;i++){
//            if(num==arr[i]) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public static void dominodown(int[] arr){
//        for(int i=0;i<arr.length-1;i++){
//            swap(arr,i,i+1);
//        }
//    }





    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size=0;
        System.out.println("Number of convo:");
        int n = sc.nextInt();
        System.out.println("Number of display:");
        int k = sc.nextInt();
        Queue<Integer> screen = new Queue<Integer>() {
            @Override
            public boolean add(Integer integer) {
                return false;
            }

            @Override
            public boolean offer(Integer integer) {
                return false;
            }

            @Override
            public Integer remove() {
                return 0;
            }

            @Override
            public Integer poll() {
                return 0;
            }

            @Override
            public Integer element() {
                return 0;
            }

            @Override
            public Integer peek() {
                return 0;
            }

            @Override
            public int size() {
                return 0;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public boolean contains(Object o) {
                return false;
            }

            @Override
            public Iterator<Integer> iterator() {
                return null;
            }

            @Override
            public Object[] toArray() {
                return new Object[0];
            }

            @Override
            public <T> T[] toArray(T[] a) {
                return null;
            }

            @Override
            public boolean remove(Object o) {
                return false;
            }

            @Override
            public boolean containsAll(Collection<?> c) {
                return false;
            }

            @Override
            public boolean addAll(Collection<? extends Integer> c) {
                return false;
            }

            @Override
            public boolean removeAll(Collection<?> c) {
                return false;
            }

            @Override
            public boolean retainAll(Collection<?> c) {
                return false;
            }

            @Override
            public void clear() {

            }
        };
        System.out.println("Enter the messages ID: ");
        for(int i=0 ;i<n;i++){
            int a = sc.nextInt();
            if(screen.contains(a)){
                continue;
            }else{
                screen.offer(a);size++;
                System.out.println(a + "was added.");
                //System.out.println(screen.size());
                if(size>k){screen.poll();System.out.println("Size is now "+ size);size--;}
            }
        }
        for(int i = 0;i<size;i++){
            screen.peek();
            screen.poll();
        }





    }
}
