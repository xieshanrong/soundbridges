package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE; 
import org.apache.ibatis.annotations.Param; 

public interface LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_30DC60AF19FD05A52A3719624899EAFE> getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(@Param("filter") VideoBusinessCardsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(@Param("filter") VideoBusinessCardsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
