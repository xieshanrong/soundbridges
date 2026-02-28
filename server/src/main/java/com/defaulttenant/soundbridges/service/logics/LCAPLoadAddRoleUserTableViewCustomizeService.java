package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPLoadAddRoleUserTableViewCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadAddRoleUserTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadAddRoleUserTableViewCustomizeServiceMapper lCAPLoadAddRoleUserTableViewCustomizeServiceMapper;

    public List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> lCAPLoadAddRoleUserTableView(List<String> userIds, Long roleId) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> result = new ArrayList<>();
        userIds = Buildins.function().listTransform(lCAPLoadAddRoleUserTableViewCustomizeServiceMapper.getAnonymousStructure_D3C141F14DDB285E013F326A05141913(roleId), (item) -> item.lCAPUserRoleMapping.userId); 
        result = lCAPLoadAddRoleUserTableViewCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userIds); 
        return result;
    } 

}
