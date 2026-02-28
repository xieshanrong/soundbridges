package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.MiddleNumRecordVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface AddMiddleRecordCustomizeServiceMapper {

List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(@Param("vo") MiddleNumRecordVoStructure vo); 

}
