package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface FetchFaceToFaceSessionPageCustomizeServiceMapper {

List<AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12> getSql1(@Param("offsetSize") Long offsetSize, @Param("size") Long size, @Param("sessionType") SessionTypeEnumEnum sessionType, @Param("userId") String userId); 

}
