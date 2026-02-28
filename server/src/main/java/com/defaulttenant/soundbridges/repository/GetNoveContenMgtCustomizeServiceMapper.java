package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetNoveContenMgtCustomizeServiceMapper {

List<AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE> getSql1(@Param("chapterId") Long chapterId, @Param("userId") String userId); 

}
