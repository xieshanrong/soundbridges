package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundBridgesActionRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserOperationLogPageTableView_Co_1CustomizeServiceMapper {

List<AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9> getAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9(@Param("filter") SoundBridgesActionRecordsEntity filter, @Param("phoneStr") String phoneStr, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9(@Param("filter") SoundBridgesActionRecordsEntity filter, @Param("phoneStr") String phoneStr, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

List<AnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F9> getAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F91(@Param("filter") SoundBridgesActionRecordsEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_A4AA1CD2EAB6D4013E9441D763C0A6F91(@Param("filter") SoundBridgesActionRecordsEntity filter, @Param("statime") ZonedDateTime statime, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("endtime") ZonedDateTime endtime, @Param("sort") String sort, @Param("order") String order); 

}
