package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.MesTokenVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetMesTokenCustomizeServiceMapper {

List<AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26> getAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(@Param("vo") MesTokenVoStructure vo); 

}
