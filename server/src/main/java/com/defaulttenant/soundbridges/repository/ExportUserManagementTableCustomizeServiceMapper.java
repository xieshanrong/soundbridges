package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7ECA30EA72866094A29423C0C48D123; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface ExportUserManagementTableCustomizeServiceMapper {

List<AnonymousStructure_F7ECA30EA72866094A29423C0C48D123> getSql1(@Param("userReq") UserReqStructure userReq); 

}
