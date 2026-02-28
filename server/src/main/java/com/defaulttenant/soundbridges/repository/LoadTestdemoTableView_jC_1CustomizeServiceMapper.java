package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadTestdemoTableView_jC_1CustomizeServiceMapper {

List<AnonymousStructure_7CC303023B16FC6482D95AF40ABD7523> getAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(@Param("filter") FileUploadRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_7CC303023B16FC6482D95AF40ABD7523(@Param("filter") FileUploadRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
