package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D9DE0BD837DF70EE6F3D0AA9BB053AFA; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetActivityStatusCustomizeServiceMapper {

List<AnonymousStructure_D9DE0BD837DF70EE6F3D0AA9BB053AFA> getAnonymousStructure_D9DE0BD837DF70EE6F3D0AA9BB053AFA(); 

List<String> getSql1(@Param("userid") String userid); 

}
