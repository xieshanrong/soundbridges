package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD40A8E6775E5E2A74F645051A097125; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8; 
import com.defaulttenant.soundbridges.repository.GetRewardCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetRewardCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetRewardCustomizeServiceMapper getRewardCustomizeServiceMapper;

    public Map<String, Object> getReward() {
        String userid = "";
        List<AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8> rewardList = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_BD40A8E6775E5E2A74F645051A097125>> list = new LambdaParamWrapper<>(new ArrayList<>());
        AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8 head = new AnonymousStructure_DF735ACFE8797BE9BAA6E4CA999099D8();
        Map<String, Object> newMap = new HashMap<>();
        Map<String, Object> result = new HashMap<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        rewardList = getRewardCustomizeServiceMapper.getSql1(userid); 
        list.param = getRewardCustomizeServiceMapper.getSql2(userid); 
        newMap = Buildins.function().newWithInitiation(new HashMap<String, Object>(), _map1 -> {
    _map1.put("list", list.param);
} ); 
        if ((Buildins.function().length(rewardList).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(rewardList); 
            Buildins.function().mapPut(newMap, "receivedTotalAmount", new BigDecimal(head.receivedTotalAmount));
            Buildins.function().mapPut(newMap, "pendingCount", new BigDecimal(head.pendingCount));
        } else {
            Buildins.function().mapPut(newMap, "receivedTotalAmount", new BigDecimal(0L));
            Buildins.function().mapPut(newMap, "pendingCount", new BigDecimal(0L));
        } 

        result = newMap; 
        return result;
    } 

}
