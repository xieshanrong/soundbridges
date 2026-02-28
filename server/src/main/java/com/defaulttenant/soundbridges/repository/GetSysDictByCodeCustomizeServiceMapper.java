package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetSysDictByCodeCustomizeServiceMapper {

List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(@Param("sysDictItemCode") String sysDictItemCode, @Param("sysDictGroupCode") String sysDictGroupCode); 

}
