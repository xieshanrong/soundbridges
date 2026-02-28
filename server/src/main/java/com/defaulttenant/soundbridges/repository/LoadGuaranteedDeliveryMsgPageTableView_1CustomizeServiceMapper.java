package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B> getAnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B(@Param("filter") GuaranteedDeliveryMsgConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6103B989FFFCE034D807265DBEBAEC7B(@Param("filter") GuaranteedDeliveryMsgConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
