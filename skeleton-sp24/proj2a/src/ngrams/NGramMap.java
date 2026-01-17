package ngrams;
import edu.princeton.cs.algs4.In;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static ngrams.TimeSeries.MAX_YEAR;
import static ngrams.TimeSeries.MIN_YEAR;

/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 *
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {

    // TODO: Add any necessary static/instance variables.

    /**
     * 根据单词文件名和计数文件名构建 NGram 映射表。
     */
    private Map<String, TimeSeries> wordsHistory; 
    private Map<Integer, Double> totalwordsofyear; 
    public NGramMap(String wordsFilename, String countsFilename) {
        this.wordsHistory = new HashMap<>();
        this.totalwordsofyear = new HashMap<>();
        In countsReader = new In(wordsFilename);
        while(!countsReader.empty()){
        String word = countsReader.readString();
        int year = countsReader.readInt();
        double count = countsReader.readDouble();
        countsReader.readInt(); 
        TimeSeries ts = wordsHistory.get(word);
        if (ts == null) { 
            ts = new TimeSeries();
            wordsHistory.put(word, ts);
        }
        ts.put(year, count);}
        // 这是修正后的第二部分代码
        In totalReader = new In(countsFilename);
// 对于逐行读取的文件，使用 hasNextLine() / readLine() 是最稳妥的
        while (totalReader.hasNextLine()) {
        String line = totalReader.readLine();
    // 按照逗号分割字符串，得到一个字符串数组
        String[] parts = line.split(",");

    // 从数组中解析出需要的数据
    // parts[0] 是年份， parts[1] 是总数
    int totalyear = Integer.parseInt(parts[0]);
    double totalcount = Double.parseDouble(parts[1]);

    // 将数据放入 Map
    this.totalwordsofyear.put(totalyear, totalcount);
}
    }

    /**
     * 提供在起始年份和结束年份之间（包含两端）关于词语的历史记录。
     * 返回的时间序列应为副本，而非指向此 NGramMap 时间序列的链接。换
     * 言之，对此函数返回对象所做的更改不应同时影响
     * NGramMap。这也被称为"防御性副本"。若该词语未在数据文件中出现，
*      返回一个空的 TimeSeries。
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        TimeSeries fullHistory = wordsHistory.get(word);

    // 2. **健壮性检查**：检查这个单词是否存在
    if (fullHistory == null) {
        // 如果单词不存在，返回一个全新的、空的 TimeSeries
        return new TimeSeries(); 
    }

    // 3. 如果单词存在，就使用我们之前讨论过的构造函数来创建并返回一个筛选后的副本
    return new TimeSeries(fullHistory, startYear, endYear);
    }

    /**
     * 提供单词 WORD 的历史记录。返回的 TimeSeries 应为副本，而不是指向
     * NGramMap 的 TimeSeries 的链接。换言之，对此函数返回的对象所做的更改
     * 不应也影响 NGramMap。这也称为“防御性拷贝”。如果该单词
     * 不在数据文件中，则返回一个空的 TimeSeries。
     */
    public TimeSeries countHistory(String word) {
        TimeSeries fullHistory = wordsHistory.get(word);
    if (fullHistory == null) { 
        return new TimeSeries(); 
    }
    TimeSeries returnTimeSeries = new TimeSeries();
    for (int year : fullHistory.keySet()) {
    returnTimeSeries.put(year, fullHistory.get(year));}
    return returnTimeSeries;    
    }

    /**
     * 返回所有卷册中每年记录单词总量的防御性副本。
     */
    public TimeSeries totalCountHistory() {
    TimeSeries returnTimeSeries = new TimeSeries();
    for (int year : totalwordsofyear.keySet()) {
    returnTimeSeries.put(year, totalwordsofyear.get(year));}
    return returnTimeSeries;    
        
    }

    /**
     * 提供一个时间序列，其中包含 WORD 在 STARTYEAR 至 ENDYEAR 之间每年的相对频率（包括起始年和结束年）。如果该词不在数据文件中，则返回一个空的时间序列。
     * 和 ENDYEAR，包括两端。如果单词不在数据文件中，则返回一个空的
     * 时间序列。
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        TimeSeries fullHistory = wordsHistory.get(word);
    if (fullHistory == null) { 
        return new TimeSeries(); 
    }
    TimeSeries returnTimeSeries = new TimeSeries(fullHistory,startYear,endYear);
    for (int year : returnTimeSeries.keySet()) {
    returnTimeSeries.put(year, fullHistory.get(year)/totalwordsofyear.get(year));}
    return returnTimeSeries;    
    }

    /**
     *提供一个时间序列，包含每年该词相对于当年所有词的相对频率。
* 如果该词不在数据文件中，则返回空。
* 时间序列。
     */
    public TimeSeries weightHistory(String word) {
      TimeSeries fullHistory = wordsHistory.get(word);
    if (fullHistory == null) { 
        return new TimeSeries(); 
    }
    TimeSeries returnTimeSeries = new TimeSeries();
    for (int year : fullHistory.keySet()) {
    returnTimeSeries.put(year, fullHistory.get(year)/totalwordsofyear.get(year));}
    return returnTimeSeries;    
    }
    

    /**
     * 提供在 STARTYEAR 和
     * ENDYEAR（包含两端）之间，WORDS 中所有单词每年的相对频率总和。如果某个单词在此时间范围内不存在，请忽略该单词
     * 而不是抛出异常。
     */
    public TimeSeries summedWeightHistory(Collection<String> words,int startYear, int endYear) {
        TimeSeries returnTimeSeries = new TimeSeries();
        for(String word : words){
            returnTimeSeries=returnTimeSeries.plus(weightHistory(word,startYear,endYear));
        }
        return returnTimeSeries;
    }

    /**
     * 返回 WORDS 中所有单词每年相对频率的总和。如果某个单词不存在
* 如果在该时间范围内不存在，则忽略它而不是抛出异常。
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        TimeSeries returnTimeSeries = new TimeSeries();
        for(String word : words){
            returnTimeSeries=returnTimeSeries.plus(weightHistory(word));
        }
        return returnTimeSeries;
    }

    
}
