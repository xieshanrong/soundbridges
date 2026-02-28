package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetLogicMetaByNameCustomizeServiceMapper {

List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(@Param("name") String name); 

}
