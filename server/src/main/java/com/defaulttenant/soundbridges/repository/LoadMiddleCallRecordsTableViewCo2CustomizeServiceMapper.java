package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadMiddleCallRecordsTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546> getAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(@Param("filter") MiddleCallRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(@Param("filter") MiddleCallRecordsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
