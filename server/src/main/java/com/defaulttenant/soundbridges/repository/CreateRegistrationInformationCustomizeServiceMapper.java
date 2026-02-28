package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CACD5355A1D182591C8B4B78879C230; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateRegistrationInformationCustomizeServiceMapper {

List<AnonymousStructure_6CACD5355A1D182591C8B4B78879C230> getAnonymousStructure_6CACD5355A1D182591C8B4B78879C230(@Param("denseUserPhone") String denseUserPhone, @Param("userId") String userId, @Param("denseUserIdNumber") String denseUserIdNumber); 

}
