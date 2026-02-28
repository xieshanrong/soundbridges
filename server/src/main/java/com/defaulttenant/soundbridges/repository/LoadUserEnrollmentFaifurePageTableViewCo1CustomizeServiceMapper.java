package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserEnrollmentFailureListEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserEnrollmentFaifurePageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3> getAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(@Param("filter") UserEnrollmentFailureListEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_BEBB23DA1F8B8BA390CE7C8980FCA4F3(@Param("filter") UserEnrollmentFailureListEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
