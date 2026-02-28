package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.AgreementEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadPrivacyTableView_2CustomizeServiceMapper {

List<AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E> getAnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E(@Param("filter") AgreementEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E(@Param("filter") AgreementEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
