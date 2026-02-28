package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8D570B91F379C315936BA649AD1B5688; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface NewCloudUploadFirstStageCustomizeServiceMapper {

List<AnonymousStructure_8D570B91F379C315936BA649AD1B5688> getAnonymousStructure_8D570B91F379C315936BA649AD1B5688(@Param("userId") String userId); 

List<AnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9> getAnonymousStructure_AA88E787C051FE2AABF408DA03B3B8A9(@Param("userId") String userId); 

}
