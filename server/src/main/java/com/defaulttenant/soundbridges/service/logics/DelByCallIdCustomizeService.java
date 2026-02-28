package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.CallRelReqStructure; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.NumericLiteralQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.logicCalculate.AndQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.CallRecordsEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelByCallIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CallRecordsEntityService callRecordsEntityService;

    public void delByCallId(CallRelReqStructure vo) {
        if (Buildins.function().hasValue(vo.callId)) {
            callRecordsEntityService.deleteBy(new AndQueryFilter().left(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "callId", "callId", new ColumnQueryFilter.Property("", "callId"))).right(new IdentifierQueryFilter("callId", vo.callId))).right(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "isAdd", "isAdd", new ColumnQueryFilter.Property("", "isAdd"))).right(new NumericLiteralQueryFilter("0"))));
        } else {
        } 

        return ;
    } 

}
