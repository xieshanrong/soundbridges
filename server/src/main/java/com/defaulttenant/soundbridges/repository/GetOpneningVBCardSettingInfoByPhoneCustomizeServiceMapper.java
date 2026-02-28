package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_53B71F14AC12E8C145752775F198B69E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetOpneningVBCardSettingInfoByPhoneCustomizeServiceMapper {

List<AnonymousStructure_53B71F14AC12E8C145752775F198B69E> getAnonymousStructure_53B71F14AC12E8C145752775F198B69E(@Param("phone") String phone); 

}
