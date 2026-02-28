package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8D570B91F379C315936BA649AD1B5688; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface NewCloudUploadThirdStageCustomizeServiceMapper {

List<AnonymousStructure_8D570B91F379C315936BA649AD1B5688> getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(@Param("userId") String userId); 

}
