package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.UserCancelRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserCancelRecordTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788> getAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(@Param("filter") UserCancelRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_C86B3AC6B5F0F95B81928FA901B76788(@Param("filter") UserCancelRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
