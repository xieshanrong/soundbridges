package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundActivityWhitelistEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_003DD2C861094519784E497195EE1E2A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadActivityWhitelistTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_003DD2C861094519784E497195EE1E2A> getAnonymousStructure_003DD2C861094519784E497195EE1E2A(@Param("filter") SoundActivityWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_003DD2C861094519784E497195EE1E2A(@Param("filter") SoundActivityWhitelistEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
