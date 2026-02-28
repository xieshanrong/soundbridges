package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.UserActivityFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ExportActivityMsgTableCustomizeServiceMapper {

List<AnonymousStructure_A107A7B9EFAAF2A4F2598EBD09EF8F9D> getSql1(@Param("filter") UserActivityFilterStructure filter); 

}
