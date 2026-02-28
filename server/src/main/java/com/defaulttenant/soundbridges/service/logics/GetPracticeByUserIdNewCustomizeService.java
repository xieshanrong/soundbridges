package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D; 
import com.defaulttenant.soundbridges.repository.GetPracticeByUserIdNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPracticeByUserIdNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPracticeByUserIdNewCustomizeServiceMapper getPracticeByUserIdNewCustomizeServiceMapper;

    public List<AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D> getPracticeByUserIdNew() {
        String userid = "";
        List<AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D> list = new ArrayList<>();
        List<AnonymousStructure_BC42584C072ACDD433CD8CC4DEAA285D> result = new ArrayList<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        list = getPracticeByUserIdNewCustomizeServiceMapper.getSql1(userid); 
        result = list; 
        return result;
    } 

}
