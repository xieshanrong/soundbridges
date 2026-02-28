package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.AiPromptsConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAiPromptsConfigPageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2> getAnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2(@Param("filter") AiPromptsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_8EABBA96C173F05EE3EE64630A3084A2(@Param("filter") AiPromptsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
