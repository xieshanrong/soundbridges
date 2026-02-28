package com.defaulttenant.soundbridges.repository; 

import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D; 
import java.util.List; 
import org.apache.ibatis.annotations.Param; 

public interface GetActivityDisplayCustomizeServiceMapper {

List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(@Param("activityId") Long activityId); 

List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> getAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(@Param("item") AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32 item); 

}
