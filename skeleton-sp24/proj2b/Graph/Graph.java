package skeleton.sp24.proj2b.graph; // 修正了包名

// 导入所有需要的类
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * 一个表示有向图的数据结构，使用邻接表实现。
 * Key是节点的ID，Value是该节点直接指向的邻居节点的ID列表。
 */
public class Graph {
    // 变量名建议使用 adj (adjacency list的缩写) 或 graph，比 node 更清晰
    private Map<Integer, List<Integer>> adj;

    /**
     * 构造函数 (Constructor)
     * 当一个 Graph 对象被创建时，在这里初始化内部的 Map。
     * 这确保了 Map 只被创建一次。
     */
    public Graph() {
        this.adj = new HashMap<>();
    }

    /**
     * 向图中添加一个节点。
     * 如果节点已存在，则此方法不执行任何操作。
     * @param id 要添加的节点的ID
     */
    public void addNode(int id) {
        // putIfAbsent: 只有当id这个键(key)不存在时，才会将id和新的ArrayList关联起来。
        // 这完美地解决了你“如何确保这个单词从未被添加过”的问题。
        adj.putIfAbsent(id, new ArrayList<>());
    }

    /**
     * 向图中添加一条从 id 指向 nextId 的有向边。
     * 在添加边之前，会确保两个节点都已存在于图中。
     * @param id      边的起始节点的ID (父节点/上位词)
     * @param nextId  边的结束节点的ID (子节点/下位词)
     */
    public void addEdge(int id, int nextId) {
        // 1. 确保起始节点和结束节点都存在于图中
        addNode(id);
        addNode(nextId);

        // 2. 获取起始节点的邻居列表，并将结束节点添加进去
        adj.get(id).add(nextId);
    }

    /**
     * 获取一个节点的所有直接邻居（下位词）。
     * @param id 要查询的节点的ID
     * @return 包含所有邻居ID的列表。如果节点不存在，可以返回null或空列表。
     */
    public List<Integer> getNeighbors(int id) {
        return adj.get(id);
    }
}
