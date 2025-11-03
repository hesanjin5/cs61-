import java.util.TreeMap;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map; // 1. 需要导入 Map 接口

public class MapExercises{
    public Map<Integer, Integer> squares(List<Integer> nums){
        // 2. 需要创建一个 Map 对象来存储结果
        Map<Integer, Integer> resultMap = new TreeMap<>();
        
        for (int num : nums){
            // 3. 使用 num * num 计算平方，并放入 map 中
            // 4. 语句末尾需要分号
            resultMap.put(num, num * num);
        }
        
        // 5. 方法需要返回创建的 map
        return resultMap;
    }
}