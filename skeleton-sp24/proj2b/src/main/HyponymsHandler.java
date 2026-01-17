package main;

import browser.NgordnetQuery; // NgordnetQueryHandler需要这个
import browser.NgordnetQueryHandler; // 假设你的类实现了这个接口
import edu.princeton.cs.algs4.In;
import skeleton.sp24.proj2b.graph.Graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// 你的类应该继承 NgordnetQueryHandler
public class HyponymsHandler extends NgordnetQueryHandler {
    // 使用更准确的数据结构
    private Map<Integer, List<String>> idToWords;
    private Map<String, List<Integer>> wordToIds;
    private Graph wordNetGraph;

    // 构造函数：这里只为了展示如何解析文件
    // 更好的设计是传入一个已经构建好的 WordNet 对象
    public HyponymsHandler(String synsetsFile, String hyponymsFile) {
        // 1. 初始化数据结构
        idToWords = new HashMap<>();
        wordToIds = new HashMap<>();
        wordNetGraph = new Graph();

        // 2. 解析 synsets.txt 文件
        In synsetsReader = new In(synsetsFile);
        while (synsetsReader.hasNextLine()) {
            String line = synsetsReader.readLine();
            String[] parts = line.split(","); // 按逗号分割

            int id = Integer.parseInt(parts[0]);
            String[] words = parts[1].split(" "); // 第二部分是同义词，按空格分割
            // parts[2] 是定义，我们忽略它

            // 填充 idToWords
            List<String> wordList = new ArrayList<>();
            for (String word : words) {
                wordList.add(word);
            }
            idToWords.put(id, wordList);

            // 填充 wordToIds
            for (String word : words) {
                wordToIds.putIfAbsent(word, new ArrayList<>());
                wordToIds.get(word).add(id);
            }
        }

        // 3. 解析 hyponyms.txt 文件 (解决你的核心问题)
        In hyponymsReader = new In(hyponymsFile);
        while (hyponymsReader.hasNextLine()) {
            String line = hyponymsReader.readLine();
            String[] parts = line.split(","); // 同样，按逗号分割

            // 第一个ID是父节点
            int parentId = Integer.parseInt(parts[0]);

            // 从第二个ID开始，都是子节点
            for (int i = 1; i < parts.length; i++) {
                int childId = Integer.parseInt(parts[i]);
                // 调用你已经写好的 addEdge 方法
                wordNetGraph.addEdge(parentId, childId);
            }
        }
    }

@Override
public String handle(NgordnetQuery q) {
    List<String> queryWords = q.words();
    Set<Integer> startingIds = new HashSet<>();

    // 步骤 1: 收集所有输入单词对应的全部起始ID。
    // 这个循环只做一件事：填充 startingIds。
    for (String word : queryWords) {
        List<Integer> idsForWord = wordToIds.get(word);
        if (idsForWord != null) {
            startingIds.addAll(idsForWord);
        }
    }

    // 步骤 2: 收集所有起始ID及其所有后代ID。
    Set<Integer> allHyponymIds = new HashSet<>();
    for (int startId : startingIds) {
        // 对每一个起始ID，进行一次图的遍历（DFS），并将所有后代ID收集起来
        collectDescendantIds(startId, allHyponymIds);
    }

    // 步骤 3: 将所有收集到的ID转换成单词。
    Set<String> resultWords = new HashSet<>();
    for (int id : allHyponymIds) {
        // 使用 addAll，因为一个ID可能对应多个同义词
        resultWords.addAll(idToWords.get(id));
    }

    // 步骤 4: 对结果进行排序并格式化输出。
    // 直接在Set上排序不方便，先转成List
    List<String> sortedWords = new ArrayList<>(resultWords);
    Collections.sort(sortedWords);

    return sortedWords.toString(); // 返回 [word1, word2, ...] 的格式
}


/**
 * 一个递归辅助方法 (DFS)，用于收集一个节点及其所有后代节点的ID。
 * @param id           当前要访问的节点的ID
 * @param collectedIds 一个集合，用于存储所有访问过的节点的ID，以避免重复工作和无限循环
 */
private void collectDescendantIds(int id, Set<Integer> collectedIds) {
    // 如果这个ID已经被处理过，直接返回，避免重复计算。
    if (collectedIds.contains(id)) {
        return;
    }

    // 将当前ID添加到结果集中。
    collectedIds.add(id);

    // 获取当前节点的所有直接孩子（直接下位词）
    // 最好在你的Graph类里加一个getNeighbors方法
    List<Integer> children = wordNetGraph.getNeighbors(id); 

    // 如果有孩子节点，就对每个孩子进行递归调用
    if (children != null) {
        for (int childId : children) {
            collectDescendantIds(childId, collectedIds);
        }
    }
}
}
