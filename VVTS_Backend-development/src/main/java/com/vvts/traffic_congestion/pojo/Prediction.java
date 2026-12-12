package com.vvts.traffic_congestion.pojo;

import lombok.Getter;
import lombok.Setter;

/**
 *  @author Hari Poudel
 * 
 */
@Getter
@Setter
public class Prediction {
    private String location;
    private double traffic;
}
