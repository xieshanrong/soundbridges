package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DB11DB070E59CA3CF50863F28883D060; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadActivityStatisticsPageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_DB11DB070E59CA3CF50863F28883D060> getAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(@Param("filter") ActivityStatisticsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(@Param("filter") ActivityStatisticsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
