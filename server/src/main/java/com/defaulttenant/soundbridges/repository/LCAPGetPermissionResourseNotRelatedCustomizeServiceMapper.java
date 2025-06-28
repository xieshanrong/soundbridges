package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetPermissionResourseNotRelatedCustomizeServiceMapper {

List<AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6> getAnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6(@Param("relatedResourceId") List<Long> relatedResourceId); 

}
