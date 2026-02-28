package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadActivityResourceCollectionRecordTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_23298E78E8E4E79FB457E79A7280F20D> getAnonymousStructure_23298E78E8E4E79FB457E79A7280F20D(@Param("filter") ActivityResourceCollectionRecordEntity filter, @Param("EndTime") ZonedDateTime EndTime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("StartTime") ZonedDateTime StartTime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_23298E78E8E4E79FB457E79A7280F20D(@Param("filter") ActivityResourceCollectionRecordEntity filter, @Param("EndTime") ZonedDateTime EndTime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("StartTime") ZonedDateTime StartTime, @Param("sort") String sort, @Param("order") String order); 

}
