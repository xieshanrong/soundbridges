package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadVideoBusinessCardsConfigPageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E> getAnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E(@Param("filter") VideoBusinessCardsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_A6D58BFEB56122AFA7928BE00265FC7E(@Param("filter") VideoBusinessCardsConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
