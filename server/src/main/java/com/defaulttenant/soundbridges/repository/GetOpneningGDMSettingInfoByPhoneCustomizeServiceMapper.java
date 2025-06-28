package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5448A1BEFEF4345473EBD825020840F9; 
import org.apache.ibatis.annotations.Param; 

public interface GetOpneningGDMSettingInfoByPhoneCustomizeServiceMapper {

List<AnonymousStructure_5448A1BEFEF4345473EBD825020840F9> getAnonymousStructure_5448A1BEFEF4345473EBD825020840F9(@Param("phone") String phone); 

}
