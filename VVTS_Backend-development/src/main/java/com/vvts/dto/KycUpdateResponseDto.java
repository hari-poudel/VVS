package com.vvts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @auther: Hari Poudel
 
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class KycUpdateResponseDto {

    private Integer userId;

    private String citizenshipNo;

    private String name;

    private String profilePictureUrl;

    private String citizenshipFontUrl;

    private String citizenshipBackUrl;

}
