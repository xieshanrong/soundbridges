package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetBannerListCustomizeServiceMapper {

List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E> getSql1(@Param("userid") String userid); 

}
