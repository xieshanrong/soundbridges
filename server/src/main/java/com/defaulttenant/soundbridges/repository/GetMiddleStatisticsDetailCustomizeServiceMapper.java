package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetMiddleStatisticsDetailCustomizeServiceMapper {

List<AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750> getSql1(@Param("hasNumA") Boolean hasNumA, @Param("fiter") MiddleCallRecordsEntity fiter); 

}
