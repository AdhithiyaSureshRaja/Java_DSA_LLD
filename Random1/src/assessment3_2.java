import java.util.*;

public class assessment3_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr =  new ArrayList<>(List.of(45,90,10,30,25));

        int sum = arr.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println( sum);
    }
}
