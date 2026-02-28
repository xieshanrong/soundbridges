package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CatalogRecordsEntity; 
import com.defaulttenant.soundbridges.repository.QueryFirstLevelCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryFirstLevelCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryFirstLevelCustomizeServiceMapper queryFirstLevelCustomizeServiceMapper;

    public CatalogRecordsEntity queryFirstLevel(String userid) {
        List<CatalogRecordsEntity> rsp = new ArrayList<>();
        CatalogRecordsEntity head = new CatalogRecordsEntity();
        CatalogRecordsEntity result = new CatalogRecordsEntity();
        rsp = Buildins.function().listTransform(queryFirstLevelCustomizeServiceMapper.getAnonymousStructure_ADFBD7CA6DD37AFBBA96AC1A5DCC0D42(userid), (item) -> item.catalogRecords); 
        if ((Buildins.function().length(rsp).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(rsp); 
            result = head; 
        } else {
        } 

        return result;
    } 

}
