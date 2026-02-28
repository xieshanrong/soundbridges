package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C8EEA7952CEC70E57848E8C341D00109; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadPermissionManagementTableViewCustomizeServiceMapper {

List<AnonymousStructure_C8EEA7952CEC70E57848E8C341D00109> getAnonymousStructure_C8EEA7952CEC70E57848E8C341D00109(@Param("filter") LCAPPermission filter); 

List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(@Param("filter") LCAPPermission filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

Long countAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(@Param("filter") LCAPPermission filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size); 

}
