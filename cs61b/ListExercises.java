import java.util.ArrayList;
import java.util.List;

public class ListExercises{
    public int sum(List<Integer> L){
        int totalSum = 0;
        // 对于 L 中的每一个元素 num...
        for (int num : L) {
            totalSum = totalSum + num;
        }
        return totalSum;
    }
}