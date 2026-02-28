package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.AiPrompysParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadAITrainingTableView_1CustomizeServiceMapper {

List<AnonymousStructure_E13168215C8994274EBF20C1DE2BBF41> getAnonymousStructure_E13168215C8994274EBF20C1DE2BBF41(@Param("filter") AiPrompysParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_E13168215C8994274EBF20C1DE2BBF41(@Param("filter") AiPrompysParamStructure filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
