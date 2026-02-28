package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadReportResultsMainTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1> getAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(@Param("filter") ReportResultsMainEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(@Param("filter") ReportResultsMainEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
