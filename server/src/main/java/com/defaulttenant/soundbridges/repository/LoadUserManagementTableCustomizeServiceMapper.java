package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserManagementTableCustomizeServiceMapper {

List<AnonymousStructure_4DE40A2D651D8303CBD36845F6E24D68> getSql1(@Param("userReq") UserReqStructure userReq, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

Long countSql1(@Param("userReq") UserReqStructure userReq, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

}
