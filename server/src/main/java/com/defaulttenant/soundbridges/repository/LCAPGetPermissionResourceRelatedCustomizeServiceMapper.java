package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPermissionResourceRelatedCustomizeServiceMapper {

List<AnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C> getAnonymousStructure_53CA2F6F6A03F8C3D4CDE3AA6CF7AE9C(@Param("permissinId") Long permissinId); 

}
