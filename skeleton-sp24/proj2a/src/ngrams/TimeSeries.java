package ngrams;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {

    /** If it helps speed up your code, you can assume year arguments to your NGramMap
     * are between 1400 and 2100. We've stored these values as the constants
     * MIN_YEAR and MAX_YEAR here. */
    public static final int MIN_YEAR = 1400;
    public static final int MAX_YEAR = 2100;

    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
    }

    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        
        for (int year : ts.keySet()) {
        if(year>=startYear&&year<=endYear){
          put(year, ts.get(year));
        }
        
        
}
    }

    /**
     * Returns all years for this TimeSeries (in any order).
     */
    public List<Integer> years() {
        List<Integer> returnlist=new ArrayList<>();
        for (int year : keySet()) {
        returnlist.add(year);
        
    }
     return returnlist;}

    /**
     * Returns all data for this TimeSeries (in any order).
     * Must be in the same order as years().
     */
    public List<Double> data() {
        List<Double> returnlist=new ArrayList<>();
        for (int year : keySet()) {
        returnlist.add(get(year));
        
    }
     return returnlist;}
    

    /**
     * Returns the year-wise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     *
     * If both TimeSeries don't contain any years, return an empty TimeSeries.
     * If one TimeSeries contains a year that the other one doesn't, the returned TimeSeries
     * should store the value from the TimeSeries that contains that year.
     */
    public TimeSeries plus(TimeSeries ts) {
        /*TimeSeries returnTimeSeries=new TimeSeries();
        List<Integer> listmyset = this.years();
        List<Integer> listotherset = ts.years();
        for(int year : listmyset){
            if(listotherset.contains(year)){
                returnTimeSeries.put(year, get(year)+ts.get(year));
            }
        }
        for(int year : listotherset){
            if(!listmyset.contains(year)){
                returnTimeSeries.put(year, ts.get(year));
            }
        }
        return returnTimeSeries;*/

    // 1. 创建一个新的 TimeSeries 作为结果。
    //    最简单的起点是先假设结果和 this 完全一样。
     // 假设你有一个拷贝构造函数


    TimeSeries result = new TimeSeries();
    for (int year : this.keySet()) {
        result.put(year, this.get(year));
    }
    
    
    // 2. 遍历 ts 中的所有年份
    for (int year : ts.keySet()) {
        // 直接在 this 对象上检查，这是 O(logN) 的快速操作
        if (this.containsKey(year)) {
            // 年份重叠的情况：更新 result 中的值为两者之和
            double newValue = this.get(year) + ts.get(year);
            result.put(year, newValue);
        } else {
            // 年份只存在于 ts 中的情况：直接将 ts 的数据加入 result
            result.put(year, ts.get(year));
        }
    }
    
    return result;
}
        
    
        



    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. Should return a new TimeSeries (does not modify this
     * TimeSeries).
     *
     * If TS is missing a year that exists in this TimeSeries, throw an
     * IllegalArgumentException.
     * If TS has a year that is not in this TimeSeries, ignore it.
     */
    public TimeSeries dividedBy(TimeSeries ts) {
        TimeSeries result = new TimeSeries();
    for (int year : this.keySet()) {
        result.put(year, this.get(year));
    }
    
    
    // 2. 遍历 ts 中的所有年份
    for (int year : keySet()) {
        // 直接在 this 对象上检查，这是 O(logN) 的快速操作
        if (ts.containsKey(year)) {
            // 年份重叠的情况：更新 result 中的值为两者之商
            double newValue = this.get(year) / ts.get(year);
            result.put(year, newValue);
        } else {
            
          throw new IllegalArgumentException();
        }
    }
    
    return result;
    }

   
}
