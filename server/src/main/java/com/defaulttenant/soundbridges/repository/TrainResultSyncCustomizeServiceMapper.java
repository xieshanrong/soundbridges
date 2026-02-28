package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.TrainResultSyncReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface TrainResultSyncCustomizeServiceMapper {

List<AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C> getAnonymousStructure_3BB1894C573E7D82DC6A092B178D986C(@Param("aesEnc") String aesEnc, @Param("vo") TrainResultSyncReqStructure vo); 

List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(@Param("vo") TrainResultSyncReqStructure vo, @Param("userid") String userid); 

}
