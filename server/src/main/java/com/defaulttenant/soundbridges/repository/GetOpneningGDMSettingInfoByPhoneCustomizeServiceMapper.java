package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_55622F03DF643B39E1BD78BE941CBBC9; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetOpneningGDMSettingInfoByPhoneCustomizeServiceMapper {

List<AnonymousStructure_55622F03DF643B39E1BD78BE941CBBC9> getAnonymousStructure_55622F03DF643B39E1BD78BE941CBBC9(@Param("phone") String phone); 

}
