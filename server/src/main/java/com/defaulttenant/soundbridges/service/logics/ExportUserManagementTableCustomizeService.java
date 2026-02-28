package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7ECA30EA72866094A29423C0C48D123; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.ExportUserManagementTableCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ExportUserManagementTableCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ExportUserManagementTableCustomizeServiceMapper exportUserManagementTableCustomizeServiceMapper;

    @Autowired
    private AesEncService aesEncService;

    public List<AnonymousStructure_F7ECA30EA72866094A29423C0C48D123> exportUserManagementTable(UserReqStructure userReq) {
        List<AnonymousStructure_F7ECA30EA72866094A29423C0C48D123> list = new ArrayList<>();
        List<AnonymousStructure_F7ECA30EA72866094A29423C0C48D123> result = new ArrayList<>();
        list = exportUserManagementTableCustomizeServiceMapper.getSql1(userReq); 
        for (Long index = 0L; index < list.size(); index++) {
            AnonymousStructure_F7ECA30EA72866094A29423C0C48D123 item = list.get(index.intValue());
            item.phone = aesEncService.aesEnc(item.phone); 
        } 

        result = list; 
        return result;
    } 

}
