package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetLatesFileDownloadUrlCustomizeServiceMapper {

List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(@Param("userID") String userID); 

List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(@Param("blessingRecordId") Long blessingRecordId); 

}
