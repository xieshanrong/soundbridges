package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E41468642A005CAE6ECCA0C7C7999C56; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface FetchGeneralModelUrlCustomizeServiceMapper {

List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(); 

List<AnonymousStructure_E41468642A005CAE6ECCA0C7C7999C56> getAnonymousStructure_E41468642A005CAE6ECCA0C7C7999C56(@Param("userList") List<String> userList); 

}
