import java.util.Arrays;
import java.util.List;
public class JavaExercises{
    public static int[] makeDice()
    {
       int[] array = {1,2,3,4,5,6};
       return array;
    }
    public String[] takeOrder(String customerName){
        if (customerName.equals(String "Ergun") ){
            String[] o0 = {"beyti", "pizza", "hamburger", "tea"};
            return o0;
        }else if(String.equals(String "Erik") ){
            String[] o1 = {"sushi", "pasta", "avocado", "coffee"};
            return o1;
        }else{
        return new String[3];
        }
}   public int findMinMax(int[] array){
    int min = array[0];
    int max = array[0];
    for (int i = 1;i < array.length;i++){
        if (min >array[i]){
            min = array[i];
        }
        if (max<array[i]){
            max = array[i];
        }
    }
    return max-min;
}   public List<int>hailstone(int n){
    List<int> tem = new ArrayList<>();
    tem.add(n);
    while (true){
        if(n==1){
       tem.add(n);
       return tem;
    }else if(n%2 ==0){
        n=n/2;
        tem.add(n);
    }else{
        n = 3*n+1;
        tem.add(n);
    }
}}
}