package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD601310C4A0C35E745EB9868281F485; 
import com.defaulttenant.soundbridges.repository.UnlockTaskTwoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UnlockTaskTwoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UnlockTaskTwoCustomizeServiceMapper unlockTaskTwoCustomizeServiceMapper;

    @Autowired
    private CreateUserSubtaskNewCustomizeService createUserSubtaskNewCustomizeService;

    public StandardReturnStructure unlockTaskTwo() {
        List<AnonymousStructure_BD601310C4A0C35E745EB9868281F485> list = new ArrayList<>();
        String userid = "";
        StandardReturnStructure rsp = new StandardReturnStructure();
        StandardReturnStructure result = new StandardReturnStructure();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        if (Buildins.function().hasValue(userid)) {
            list = unlockTaskTwoCustomizeServiceMapper.getSql1(userid); 
            for (Long index = 0L; index < list.size(); index++) {
                AnonymousStructure_BD601310C4A0C35E745EB9868281F485 item = list.get(index.intValue());
                rsp = createUserSubtaskNewCustomizeService.createUserSubtaskNew(TaskProgressStatusEnum.FIELD_1, item.id, Buildins.function().convert(item.materialId, String.class), userid); 
            } 

        } else {
        } 

        result = rsp; 
        return result;
    } 

}
