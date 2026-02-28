package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.UserActivityFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadProgressAndSendSmsTableViewCo2CustomizeServiceMapper {

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql1(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("receiveStatusTwenty") List<Long> receiveStatusTwenty, @Param("statusTwenty") List<Long> statusTwenty); 

Long countSql1(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("receiveStatusTwenty") List<Long> receiveStatusTwenty, @Param("statusTwenty") List<Long> statusTwenty); 

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql2(@Param("filter") UserActivityFilterStructure filter, @Param("statusSeventy") List<Long> statusSeventy, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("receiveStatusSeventy") List<Long> receiveStatusSeventy); 

Long countSql2(@Param("filter") UserActivityFilterStructure filter, @Param("statusSeventy") List<Long> statusSeventy, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("receiveStatusSeventy") List<Long> receiveStatusSeventy); 

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql3(@Param("statusHundred") List<Long> statusHundred, @Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("receiveStatusHundred") List<Long> receiveStatusHundred, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

Long countSql3(@Param("statusHundred") List<Long> statusHundred, @Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("receiveStatusHundred") List<Long> receiveStatusHundred, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql4(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("shareReceiveStatus") List<Long> shareReceiveStatus, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("shareStatus") List<Long> shareStatus); 

Long countSql4(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("shareReceiveStatus") List<Long> shareReceiveStatus, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset, @Param("shareStatus") List<Long> shareStatus); 

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql5(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

Long countSql5(@Param("filter") UserActivityFilterStructure filter, @Param("lcap_AA9F73EE_limit") Long lcap_AA9F73EE_limit, @Param("lcap_7A86C157_offset") Long lcap_7A86C157_offset); 

}
