package com.defaulttenant.soundbridges.repository; 

import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081; 
import org.apache.ibatis.annotations.Param; 

public interface LoadGuaranteedDeliveryMsgPageTableView_1CustomizeServiceMapper {

List<AnonymousStructure_6818B345DFAAE4F5A467698E72CBE081> getAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(@Param("filter") GuaranteedDeliveryMsgConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

Long countAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(@Param("filter") GuaranteedDeliveryMsgConfigEntity filter, @Param("lcap_71860C77_page") Long lcap_71860C77_page, @Param("lcap_F7BD60B7_size") Long lcap_F7BD60B7_size, @Param("sort") String sort, @Param("order") String order); 

}
