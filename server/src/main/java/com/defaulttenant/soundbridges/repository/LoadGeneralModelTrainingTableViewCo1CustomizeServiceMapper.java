package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.SoundTrainingDataEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadGeneralModelTrainingTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085> getAnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085(@Param("filter") SoundTrainingDataEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6D0168255BCF7CEF1AA9F8BE9274B085(@Param("filter") SoundTrainingDataEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
