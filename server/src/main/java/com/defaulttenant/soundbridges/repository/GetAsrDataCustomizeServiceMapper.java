package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4AD2A2F8B37232A4A99CFF5EFCF5E8B2; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetAsrDataCustomizeServiceMapper {

List<AnonymousStructure_4AD2A2F8B37232A4A99CFF5EFCF5E8B2> getAnonymousStructure_4AD2A2F8B37232A4A99CFF5EFCF5E8B2(@Param("userId") String userId, @Param("uuid") String uuid); 

}
