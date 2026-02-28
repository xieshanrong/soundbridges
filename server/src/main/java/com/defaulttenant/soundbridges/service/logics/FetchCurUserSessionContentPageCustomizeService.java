package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250; 
import com.defaulttenant.soundbridges.repository.FetchCurUserSessionContentPageCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class FetchCurUserSessionContentPageCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FetchCurUserSessionContentPageCustomizeServiceMapper fetchCurUserSessionContentPageCustomizeServiceMapper;

    public AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250 fetchCurUserSessionContentPage(Long sessionId, Long page, Long size, String type, ZonedDateTime createdTime, SessionTypeEnumEnum sessionType) {
        String userName = "";
        String userId = "";
        AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250 result = new AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        result = Buildins.function().createListPage(fetchCurUserSessionContentPageCustomizeServiceMapper.getAnonymousStructure_76A071743072FD46E866EFAFF39BA716(page, size, sessionType, createdTime, sessionId, type, userId), fetchCurUserSessionContentPageCustomizeServiceMapper.countAnonymousStructure_76A071743072FD46E866EFAFF39BA716(page, size, sessionType, createdTime, sessionId, type, userId).intValue(), AnonymousStructure_0438DA8A5ACDAB3078E7CE2869F65250.class); 
        return result;
    } 

}
