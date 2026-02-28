package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.TimbreSynthesisWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadTimbreSynthesisWhitelistTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65> getAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(@Param("filter") TimbreSynthesisWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_E240E4C7E2A861DAF431359D4EDACE65(@Param("filter") TimbreSynthesisWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
