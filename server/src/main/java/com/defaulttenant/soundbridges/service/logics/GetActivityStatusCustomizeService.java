package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2; 
import com.defaulttenant.soundbridges.repository.GetActivityStatusCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetActivityStatusCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetActivityStatusCustomizeServiceMapper getActivityStatusCustomizeServiceMapper;

    public Map<String, String> getActivityStatus() {
        List<String> list = new ArrayList<>();
        String userid = "";
        List<AnonymousStructure_99F30D8C7176DAE95894A4AC499E93A2> activityList = new ArrayList<>();
        Long activetyId = 0L;
        String canParticipate = "";
        Map<String, String> result = new HashMap<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        result = Buildins.function().newWithInitiation(new HashMap<String, String>(), _map1 -> {
    _map1.put("code", "0");
    _map1.put("canParticipate", "0");
} ); 
        if (Buildins.function().hasValue(userid)) {
            activityList = Buildins.function().listTransform(getActivityStatusCustomizeServiceMapper.getAnonymousStructure_D9DE0BD837DF70EE6F3D0AA9BB053AFA(), (item) -> item.soundActivity); 
            if ((Buildins.function().length(activityList).compareTo(0L) > 0)) {
                activetyId = Buildins.function().listHead(activityList).id; 
            } else {
            } 

            if (Buildins.function().hasValue(activetyId)) {
                list = getActivityStatusCustomizeServiceMapper.getSql1(userid); 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    canParticipate = Buildins.function().listHead(list); 
                    Buildins.function().mapPut(result, "canParticipate", canParticipate);
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
