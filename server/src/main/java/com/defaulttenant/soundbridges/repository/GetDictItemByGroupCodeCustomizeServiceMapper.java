package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_482F97A943F24B2926689AD6BE14797A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetDictItemByGroupCodeCustomizeServiceMapper {

List<AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF> getAnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF(@Param("sysDictGroupCode") String sysDictGroupCode); 

List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(@Param("dictItemId") Long dictItemId); 

}
