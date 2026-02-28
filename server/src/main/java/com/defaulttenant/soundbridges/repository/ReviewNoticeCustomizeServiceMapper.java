package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import java.time.ZonedDateTime; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ReviewNoticeCustomizeServiceMapper {

List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(@Param("nowTime") ZonedDateTime nowTime); 

List<String> getSql1(@Param("userid") String userid); 

}
