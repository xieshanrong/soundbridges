package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetMiddleRecordByCallIdCustomizeServiceMapper {

List<AnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546> getAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(@Param("callId") String callId); 

}
