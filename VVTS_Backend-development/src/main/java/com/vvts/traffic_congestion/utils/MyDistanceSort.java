package com.vvts.traffic_congestion.utils;
import java.util.Comparator;
/**
 * @auther: Hari Poudel
 
 */
public class MyDistanceSort implements Comparator {
    @Override
    public int compare(Object o1, Object o2) {
        LocationTraffic l1 = (LocationTraffic)o1;
        LocationTraffic l2 = (LocationTraffic)o2;
        if (l1.dis<l2.dis)
        {
            return -1;
        }
        return 1;
    }
}
