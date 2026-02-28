package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_855F2DE2E247981BC4E40EC484578318; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadFaceToFaceHistoryListViewCo1CustomizeServiceMapper {

List<AnonymousStructure_855F2DE2E247981BC4E40EC484578318> getAnonymousStructure_855F2DE2E247981BC4E40EC484578318(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_855F2DE2E247981BC4E40EC484578318(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
