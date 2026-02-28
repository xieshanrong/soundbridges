package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetBlessingRecordsPageDataCustomizeServiceMapper {

List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("userId") String userId, @Param("blessingRecordId") Long blessingRecordId); 

Long countAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("userId") String userId, @Param("blessingRecordId") Long blessingRecordId); 

List<AnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF> getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF1(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("userId") String userId); 

Long countAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF1(@Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("userId") String userId); 

}
