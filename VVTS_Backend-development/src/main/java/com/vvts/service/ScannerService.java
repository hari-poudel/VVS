package com.vvts.service;

import com.vvts.dto.NumberPlateScannerResponsePojo;
import com.vvts.entity.ScanImage;
import org.springframework.web.multipart.MultipartFile;

/**
 * @auther: Hari Poudel

 */
public interface ScannerService {

    NumberPlateScannerResponsePojo sacnNumberPlate(MultipartFile multipartFile) throws Exception;

    ScanImage saveScanImage(ScanImage scanImage);

}
