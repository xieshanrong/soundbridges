package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetInfoByReqIdCustomizeServiceMapper {

List<AnonymousStructure_52ED689006BABB90A88084FDF1C0E70E> getAnonymousStructure_52ED689006BABB90A88084FDF1C0E70E(@Param("req") NewCallReqStructure req); 

}
