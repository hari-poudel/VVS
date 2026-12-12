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
public class SpatialCorrelation {

    private String location;
    private List<String> correlations;

}
