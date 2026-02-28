package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.entities.ActivityResourceCollectionRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.OrderCallbackRepStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface OrderAsynCallbackCustomizeServiceMapper {

ActivityResourceCollectionRecordEntity getSql1(@Param("vo") OrderCallbackRepStructure vo); 

List<AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3> getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(@Param("ActivityResourceCollectionRecord") ActivityResourceCollectionRecordEntity ActivityResourceCollectionRecord); 

List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(@Param("phone") String phone); 

}
