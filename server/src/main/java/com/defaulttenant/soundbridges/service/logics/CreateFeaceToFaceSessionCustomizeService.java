package com.defaulttenant.soundbridges.service.logics; 

import com.cola.standardLog.api.LogService; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FaceToFaceSessionEntity; 
import com.defaulttenant.soundbridges.service.entities.FaceToFaceSessionEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateFeaceToFaceSessionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LogService logService;

    @Autowired
    private FaceToFaceSessionEntityService faceToFaceSessionEntityService;

    public FaceToFaceSessionEntity createFeaceToFaceSession(FaceToFaceSessionEntity param1) {
        FaceToFaceSessionEntity result = new FaceToFaceSessionEntity();
        logService.logMethodInput("createFeaceToFaceSession", GlobalContext.getSessionVariable().currentUser.userId, JacksonUtils.toJson(param1));
        param1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        result = faceToFaceSessionEntityService.create(param1); 
        logService.logMethodOutput("createFeaceToFaceSession", GlobalContext.getSessionVariable().currentUser.userId, JacksonUtils.toJson(result));
        return result;
    } 

}
