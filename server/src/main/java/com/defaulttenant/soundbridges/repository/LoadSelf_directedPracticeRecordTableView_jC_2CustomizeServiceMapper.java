package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.Self_directedPracticeRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadSelf_directedPracticeRecordTableView_jC_2CustomizeServiceMapper {

List<AnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED> getAnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED(@Param("filter") Self_directedPracticeRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_E55CBEDF5D8CF5B1F0A02D85DEE36CED(@Param("filter") Self_directedPracticeRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
