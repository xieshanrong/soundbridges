package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SmsSendRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6; 
import com.defaulttenant.soundbridges.repository.ExportSmsSendRecordCustomizeServiceMapper; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ExportSmsSendRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ExportSmsSendRecordCustomizeServiceMapper exportSmsSendRecordCustomizeServiceMapper;

    public List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> exportSmsSendRecord(SmsSendRecordEntity filter, ZonedDateTime startTime, ZonedDateTime endTime) {
        List<AnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6> result = new ArrayList<>();
        result = exportSmsSendRecordCustomizeServiceMapper.getAnonymousStructure_FF525B95DEB0306450028C8F60C7B0D6(filter, startTime, endTime); 
        return result;
    } 

}
