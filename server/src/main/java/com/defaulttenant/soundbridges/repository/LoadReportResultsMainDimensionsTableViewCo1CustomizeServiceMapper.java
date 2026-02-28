package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper {

List<AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E> getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(@Param("filter") ReportResultsMainDimensionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(@Param("filter") ReportResultsMainDimensionsEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
