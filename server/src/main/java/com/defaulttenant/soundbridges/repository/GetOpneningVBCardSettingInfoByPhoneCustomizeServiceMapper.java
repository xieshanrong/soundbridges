package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF5123A91320E387441D16A01F1D4961; 
import org.apache.ibatis.annotations.Param; 

public interface GetOpneningVBCardSettingInfoByPhoneCustomizeServiceMapper {

List<AnonymousStructure_FF5123A91320E387441D16A01F1D4961> getAnonymousStructure_FF5123A91320E387441D16A01F1D4961(@Param("phone") String phone); 

}
