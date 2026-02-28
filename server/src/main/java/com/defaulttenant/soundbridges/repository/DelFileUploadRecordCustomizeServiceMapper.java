package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelFileUploadRecordCustomizeServiceMapper {

List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(@Param("contentId") String contentId); 

}
