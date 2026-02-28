package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_82F9B989CB84CA450EE8E5A01A88D66E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetFollowUpProgressCustomizeServiceMapper {

List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(@Param("userId") String userId); 

List<AnonymousStructure_82F9B989CB84CA450EE8E5A01A88D66E> getSql1(@Param("readingMaterialCategoryIdList") List<Long> readingMaterialCategoryIdList); 

List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> getSql2(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser, @Param("readingMaterialCategoryIdList") List<Long> readingMaterialCategoryIdList); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(@Param("taskId") Long taskId); 

List<AnonymousStructure_27B3AF7A8FB30E0919AE8B6E5A95CE48> getSql3(@Param("userId") String userId); 

List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(@Param("global_CDD638E00095E76C42DB80D69DFDEC30_currentUser") LCAPUser global_CDD638E00095E76C42DB80D69DFDEC30_currentUser); 

List<AnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4> getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F41(@Param("userId") String userId, @Param("taskId") Long taskId); 

}
