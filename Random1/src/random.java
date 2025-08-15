//////class vehicle{
//////    private int windsheild = 1;
//////    public void wheel() {
//////        System.out.println("Wheels are 0");
//////    }
//////    public void engine(){
//////        int valve = 8;
//////    }
//////
//////    public int window(int a ,int b){
//////        return a+b;
//////
//////    }
//////
//////    public int window(int a,int b ,int c){
//////        return a+b+c;
//////    }
//////
//////    public double window(double a,double b,double c){
//////        return a+b+c;
//////    }
//////
//////}
//////
//////class rectangle{
//////    static int area=20;
//////    public int findArea(int a , int b){
//////        return a*b;
//////    }
//////    public int findArea(int a){
//////        return a*a;
//////    }
//////
//////}
//////
//////
//////
//////
//////class car extends vehicle {
//////    public void wheel(){
//////        System.out.println("Wheels are 4");
//////    }
//////    public void vehicle(){
//////    }
//////}
//////
//////
//////
//////
////////Constructor
//////
////////static 1. priority(runs it first) 2.noo need of object 3.it has a fixed memory locaion
//////                                                            //even when u change the file
//////
////////1.Polymorphism 1.Overiding 2.Overloading
////////2. Encapsulation Private Proctected
////////3. Inheritance /
////////4. Abstraction default contructor
//////
//////
//////
//////public class random {
//////    public static void main(String[] args){
//////        vehicle v1 = new vehicle();
//////        car c1 = new car();
////////        v1.wheel();
////////        c1.wheel();
////////        System.out.println(v1.window(2,5,7));
//////
//////        rectangle a = new rectangle();
//////        System.out.println(a.findArea(10));
//////        System.out.println(a.findArea(10,20));
//////        a.area=50;
//////        System.out.println(a.area);
//////        System.out.println(rectangle.area);
//////    }
//////
//////}
//////class A{
//////    public void f(){
//////        System.out.println("A");
//////    }
//////}
//////
//////class B extends A{
//////    public void f(){
//////        System.out.println("B");
//////    }
//////}
//////class C extends B{
//////    public void f(){
//////        super.f();
//////        System.out.println("C");
//////    }
//////}
////import java.lang.reflect.AnnotatedArrayType;
////import java.lang.reflect.Array;
////import java.util.*;
////public class random{
////    //int arr[] = new int[5]; // stack
////    //ArrayList<Integer> arrr = new ArrayList<>();
////    public static void main(String[] args){
////        Scanner sc = new Scanner(System.in);
////        int f1[] = new int[26];
////        int f2[] = new int[26];
//////        Map<Character,Integer> mp1 = new HashMap<>();
//////        Map<Character,Integer> mp2 = new HashMap<>();
////        String s1 = sc.nextLine().toLowerCase();
////        char arr1[] = s1.toCharArray();
////        //arr1[i] -> i
////        for(char i : arr1){
////            int index = i-'a';
////            f1[index]++;
////        }
////        String s2 = sc.nextLine().toLowerCase();
////        char arr2[] = s2.toCharArray();
////        for(char i : arr2){
////            int index = i-'a';
////            f2[index]++;
////
////        }
////        if(Arrays.equals(f1,f2)){System.out.println("it is anagram");}
////        else{System.out.println("not an anagram");}
////        //Map<Integer ,Long> mp = new HashMap<>();
//////
//////
//////        while(true){
//////            System.out.println("Enter a key:");
//////            int key = sc.nextInt();
//////            System.out.println("Enter a value:");
//////            Long value = sc.nextLong();
//////            if(mp.containsKey(key)){
//////                System.out.println("Key is already present");
//////            }else{
//////                mp.put(key,value);
//////            }
//////            System.out.println("Do you want to continue ?(1,0) ");
//////            int choice = sc.nextInt();
//////            if(choice ==1){
//////                continue;
//////            }else{
//////                break;
//////            }
//////        }
//////        System.out.println(mp);
//////        System.out.println("Enter key of the value you would like to access");
//////        int skey =sc.nextInt();
//////        System.out.println(mp.getOrDefault(skey,1000L));
//////        Set<Integer> st = new HashSet<>();
//////        System.out.println("Enter elements of the array , -1 to stop.");
//////        while(true){
//////            int a = sc.nextInt();
//////            if(st.add(a)){
//////                st.add(a);
//////            }else{
//////                System.out.println("The duplicate element is"+a);
//////            }
//////
//////        }
////
////
////
////
////    }
////}
////
////
////
//////a b c a
////// c b a
//
//import java.util.*;
//public class random{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int arr[] = new int[10];
//        int n=0;
//        for(int i =0;i<10;i++){
//            arr[i]=sc.nextInt();
//
//        }
//        for(int i =0;i< 10;i++){
//            int curr = i;
//            for (int j = i+1 ;j< 10;j++){
//                if(arr[j]<arr[i]){
//                    curr=j;
//                }
//            }
//
//            int temp = arr[i];
//            arr[i]=arr[curr];
//            arr[curr]=temp;
//
//        }
//        for (int i = 0; i < 10; i++) {
//            System.out.println(arr[i]);
//        };
//        int flag =0;
//        for (int i = 0; i <10; i++) {
//            if(arr[i]==5){
//                System.out.println("The element is at :" + i);
//                flag=1;
//            }
//        }
//        if(flag==0){
//            System.out.println("Element has not been found");
//        }
//
//    }
//}


