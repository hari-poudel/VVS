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
public class Logs {
    private List<String> storingLocations;
    private List<SpatialCorrelation> spatialCorrelation;
    private Forecasting forecasting;
}
