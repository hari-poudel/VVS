package com.vvts.traffic_congestion.pojo;

import lombok.Getter;
import lombok.Setter;

/**
 *  @author Hari Poudel
 * 
 */
@Getter
@Setter
public class PerformanceResponsePojo {
    private Integer index;
    private Double predictedTraffic;
    private Double estimateTraffic;
    private Double actualTraffic;

}
