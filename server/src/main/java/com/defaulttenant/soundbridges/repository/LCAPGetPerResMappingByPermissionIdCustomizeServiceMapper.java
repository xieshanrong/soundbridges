package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper {

List<AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94> getAnonymousStructure_B52DC2D77F606C0FB00664C43F486E94(@Param("permissionId") Long permissionId); 

}
