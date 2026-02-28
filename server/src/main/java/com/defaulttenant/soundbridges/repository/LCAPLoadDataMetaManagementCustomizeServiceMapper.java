package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPLoadDataMetaManagementCustomizeServiceMapper {

List<AnonymousStructure_0695500381F1AB551742491037C6E904> getAnonymousStructure_0695500381F1AB551742491037C6E904(@Param("search") String search); 

List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(@Param("search") String search); 

List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B451(@Param("search") String search); 

}
