package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.defaulttenant.soundbridges.repository.GetUserModelList1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserModelList1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserModelList1CustomizeServiceMapper getUserModelList1CustomizeServiceMapper;

    public List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getUserModelList1() {
        List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> result = new ArrayList<>();
        result = getUserModelList1CustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(GlobalContext.getSessionVariable().currentUser); 
        return result;
    } 

}
