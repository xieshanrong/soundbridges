package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.CallControlQueryReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface NewCallControlQueryCustomizeServiceMapper {

List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(@Param("phAes") String phAes); 

List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(@Param("vo") CallControlQueryReqStructure vo); 

List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C81(@Param("vo") CallControlQueryReqStructure vo); 

}
