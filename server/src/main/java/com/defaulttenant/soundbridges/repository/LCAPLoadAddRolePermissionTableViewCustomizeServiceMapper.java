package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F6A40F0B7DE52A99229CC213679B1A67; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadAddRolePermissionTableViewCustomizeServiceMapper {

List<AnonymousStructure_F6A40F0B7DE52A99229CC213679B1A67> getAnonymousStructure_F6A40F0B7DE52A99229CC213679B1A67(@Param("roleId") Long roleId); 

List<AnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895> getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(@Param("permissionIdList") List<Long> permissionIdList, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(@Param("permissionIdList") List<Long> permissionIdList, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
