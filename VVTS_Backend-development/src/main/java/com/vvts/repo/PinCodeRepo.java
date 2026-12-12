package com.vvts.repo;

import com.vvts.entity.PinCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * @auther: Hari Poudel
 
 */
public interface PinCodeRepo extends JpaRepository<PinCode, Integer> {

    @Query(value = "select * from pin_code pc where pc.user_id = ?1", nativeQuery = true)
    PinCode getPinCodeByUserId(Integer loginUserId);

}
