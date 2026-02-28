package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadUserModelTableView_jC_1CustomizeServiceMapper {

List<AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B> getAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B(@Param("filter") LCAPUser filter, @Param("modelId") String modelId, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B(@Param("filter") LCAPUser filter, @Param("modelId") String modelId, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

List<AnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B> getAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B1(@Param("filter") LCAPUser filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_08C4792898D9EC41D92EDF668A0D1E7B1(@Param("filter") LCAPUser filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
