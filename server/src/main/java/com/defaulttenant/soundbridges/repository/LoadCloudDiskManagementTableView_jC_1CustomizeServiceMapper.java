package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadCloudDiskManagementTableView_jC_1CustomizeServiceMapper {

List<AnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306> getAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(@Param("filter") CloudDiskRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("ph") String ph, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_37D0E4B081263CA54EDAD308B7BB6306(@Param("filter") CloudDiskRecordEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("ph") String ph, @Param("sort") String sort, @Param("order") String order); 

}
