package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.SessionTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12; 
import com.defaulttenant.soundbridges.repository.FetchFaceToFaceSessionPageCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class FetchFaceToFaceSessionPageCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FetchFaceToFaceSessionPageCustomizeServiceMapper fetchFaceToFaceSessionPageCustomizeServiceMapper;

    public List<AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12> fetchFaceToFaceSessionPage(Long page, Long size, SessionTypeEnumEnum sessionType) {
        String userId = "";
        Long offsetPage = 0L;
        Long offsetSize = 0L;
        List<AnonymousStructure_FF9D6F2E89EF899F6718B00EE5079A12> result = new ArrayList<>();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        offsetPage = (page - 1L); 
        offsetSize = (offsetPage * size); 
        result = fetchFaceToFaceSessionPageCustomizeServiceMapper.getSql1(offsetSize, size, sessionType, userId); 
        return result;
    } 

}
