package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper {

List<AnonymousStructure_0695500381F1AB551742491037C6E904> getAnonymousStructure_0695500381F1AB551742491037C6E904(@Param("saveEntityOrLogicNameList") List<String> saveEntityOrLogicNameList); 

List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(@Param("entityOrLogicNameList") List<String> entityOrLogicNameList); 

List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(@Param("saveEntityOrLogicNameList") List<String> saveEntityOrLogicNameList); 

List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE1(@Param("entityOrLogicNameList") List<String> entityOrLogicNameList); 

}
