package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B202841ADEE061731D68863F55003B0E; 
import org.apache.ibatis.annotations.Param; 

public interface LCAPGetUserResourcesCustomizeServiceMapper {

List<AnonymousStructure_B202841ADEE061731D68863F55003B0E> getAnonymousStructure_B202841ADEE061731D68863F55003B0E(@Param("userId") String userId); 

}
