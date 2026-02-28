package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.CollectionProgressEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadCollectionProgressTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> getAnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE(@Param("filter") CollectionProgressEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE(@Param("filter") CollectionProgressEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
