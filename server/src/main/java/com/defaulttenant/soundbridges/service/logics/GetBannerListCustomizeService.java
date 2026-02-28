package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.BannerTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E; 
import com.defaulttenant.soundbridges.repository.GetBannerListCustomizeServiceMapper; 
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
public class GetBannerListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetBannerListCustomizeServiceMapper getBannerListCustomizeServiceMapper;

    public Map<BannerTypeEnum, List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E>> getBannerList() {
        String userid = "";
        List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E> list = new ArrayList<>();
        Map<BannerTypeEnum, List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E>> newList = new HashMap<>();
        Map<BannerTypeEnum, List<AnonymousStructure_0215DEA12B1C66D35E920FF68341BD1E>> result = new HashMap<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        list = getBannerListCustomizeServiceMapper.getSql1(userid); 
        newList = Buildins.function().listGroupBy(list, (item) -> item.position); 
        result = newList; 
        return result;
    } 

}
