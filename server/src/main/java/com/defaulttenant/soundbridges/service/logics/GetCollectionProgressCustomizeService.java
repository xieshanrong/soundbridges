package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE; 
import com.defaulttenant.soundbridges.repository.GetCollectionProgressCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCollectionProgressCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCollectionProgressCustomizeServiceMapper getCollectionProgressCustomizeServiceMapper;

    public List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> getCollectionProgress() {
        List<AnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE> result = new ArrayList<>();
        result = getCollectionProgressCustomizeServiceMapper.getAnonymousStructure_C7F0F1C824C47DD5E631FE36002E4EAE(GlobalContext.getSessionVariable().currentUser); 
        return result;
    } 

}
