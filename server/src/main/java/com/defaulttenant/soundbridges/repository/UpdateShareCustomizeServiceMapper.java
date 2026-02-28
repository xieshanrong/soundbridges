package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.ShareReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface UpdateShareCustomizeServiceMapper {

List<AnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E> getAnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E(@Param("vo") ShareReqStructure vo); 

}
