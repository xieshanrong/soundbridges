package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DelSessionListCustomizeServiceMapper {

List<AnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19> getAnonymousStructure_1731A0137CA703EE30B3EBDBDA0E0A19(@Param("userid") String userid); 

}
