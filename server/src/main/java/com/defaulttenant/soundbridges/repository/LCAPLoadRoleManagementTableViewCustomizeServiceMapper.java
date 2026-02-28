package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_46AD55010541A3F74DAF15343A168E9E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadRoleManagementTableViewCustomizeServiceMapper {

List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> getAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(@Param("filter") LCAPRole filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(@Param("filter") LCAPRole filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
