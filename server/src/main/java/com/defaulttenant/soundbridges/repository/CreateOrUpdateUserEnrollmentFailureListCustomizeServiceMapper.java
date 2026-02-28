package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface CreateOrUpdateUserEnrollmentFailureListCustomizeServiceMapper {

List<AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3> getAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(@Param("aesPhone") String aesPhone, @Param("userEnrollmentFaulure") UserEnrollmentFailureListEntity userEnrollmentFaulure); 

}
