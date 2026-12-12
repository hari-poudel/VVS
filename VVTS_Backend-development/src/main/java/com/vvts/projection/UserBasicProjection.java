package com.vvts.projection;

/**
 * @auther: Hari Poudel
 
 */
public interface UserBasicProjection {

    Integer getUserId();

    String getAddress();

    String getEmail();

    String getContact();

    String getName();

    String getCitizenshipNo();

    String getProfilePictureUrl();

    String getCitizenshipFontUrl();

    String getCitizenshipBackUrl();

    Boolean getIsKycPending();

    Boolean getIsKycRejected();

    Boolean getIsKycCompleted();


}
