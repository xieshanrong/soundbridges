package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D3C141F14DDB285E013F326A05141913; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadUserRoleMappingTableViewCustomizeServiceMapper {

List<AnonymousStructure_D3C141F14DDB285E013F326A05141913> getAnonymousStructure_D3C141F14DDB285E013F326A05141913(@Param("filter") LCAPUserRoleMapping filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_D3C141F14DDB285E013F326A05141913(@Param("filter") LCAPUserRoleMapping filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
