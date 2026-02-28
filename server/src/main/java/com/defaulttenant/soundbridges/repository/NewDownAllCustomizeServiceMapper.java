package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface NewDownAllCustomizeServiceMapper {

List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(@Param("encPh") String encPh); 

List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(@Param("head") CloudDiskRecordEntity head, @Param("startTime") ZonedDateTime startTime, @Param("endTime") ZonedDateTime endTime); 

}
