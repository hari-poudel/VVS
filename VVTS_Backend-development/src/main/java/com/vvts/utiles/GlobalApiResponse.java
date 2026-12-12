package com.vvts.utiles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @auther: Hari Poudel
 
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GlobalApiResponse {

    private String message ;

    private Boolean status;

    private Object data;

}
