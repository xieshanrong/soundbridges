package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface DeleteUserDataNewCustomizeServiceMapper {

List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(@Param("userId") String userId); 

}
