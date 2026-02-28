package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_087C3D0F153420E25215125303ED26FB; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadProgressAndSendSmsTableViewCo3CustomizeServiceMapper {

List<AnonymousStructure_087C3D0F153420E25215125303ED26FB> getAnonymousStructure_087C3D0F153420E25215125303ED26FB(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_087C3D0F153420E25215125303ED26FB(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
