package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadMesTokenManageTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_CA19668DF905895A2D15393D5D4D7D26> getAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(@Param("filter") MessageTokenEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(@Param("filter") MessageTokenEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
