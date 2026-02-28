package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.CallPhoneEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadCallPhoneTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D> getAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(@Param("filter") CallPhoneEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_B34566DBE1042613876EBEEB6FFDB32D(@Param("filter") CallPhoneEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
