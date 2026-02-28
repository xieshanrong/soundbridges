package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5> getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(@Param("filter") ReportResultsMainWorstCasesEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(@Param("filter") ReportResultsMainWorstCasesEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
