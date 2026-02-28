package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetRecruitmentInvitationInforCustomizeServiceMapper {

List<AnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF> getAnonymousStructure_F25685D31B49F0A153094FAFEBDB92EF(@Param("userId") String userId); 

}
