package com.vvts.traffic_congestion.pojo;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 *  @author Hari Poudel
 * 
 */
@Getter
@Setter
public class Forecasting {

    private String date;
    private int day;
    private String timeInterval;
    private List<Prediction> predictions;

}
