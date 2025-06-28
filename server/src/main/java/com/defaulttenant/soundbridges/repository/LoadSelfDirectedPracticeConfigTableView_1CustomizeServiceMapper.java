package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.SelfDirectedPracticeConfigEntity; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSelfDirectedPracticeConfigTableView_1CustomizeServiceMapper {

List<AnonymousStructure_D457FC1418209B77ECBF475BCAD4F421> getAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(@Param("filter") SelfDirectedPracticeConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_D457FC1418209B77ECBF475BCAD4F421(@Param("filter") SelfDirectedPracticeConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
