package com.defaulttenant.soundbridges.web.controller.rest; 

import com.defaulttenant.soundbridges.domain.structure.OrderCallbackRepStructure; 
import com.defaulttenant.soundbridges.domain.structure.OrderCallbackRespStructure; 
import com.defaulttenant.soundbridges.service.logics.OrderAsynCallbackCustomizeService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class OrderAsynCallbackController {

    @Autowired
    private OrderAsynCallbackCustomizeService orderAsynCallbackCustomizeService;

    @PostMapping("/rest/orderAsynCallback")
    public OrderCallbackRespStructure orderAsynCallback(@RequestBody OrderCallbackRepStructure vo) throws Exception {
        return orderAsynCallbackCustomizeService.orderAsynCallback(vo);
    } 

}
