package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SecondaryNumRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfIsTwoNumberStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.service.entities.SecondaryNumRecordEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class HandleTwoNumCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private IsTwoNumberCustomizeService isTwoNumberCustomizeService;

    @Autowired
    private GetSecondaryNumCustomizeService getSecondaryNumCustomizeService;

    @Autowired
    private GetUserIdByPhCustomizeService getUserIdByPhCustomizeService;

    @Autowired
    private DeleteUserDataCustomizeService deleteUserDataCustomizeService;

    @Autowired
    private SecondaryNumRecordEntityService secondaryNumRecordEntityService;

    public void handleTwoNum(String ph) {
        LambdaParamWrapper<String> phWrapper = new LambdaParamWrapper<>(ph);
        String userid = "";
        ApiReturnOfIsTwoNumberStructure rsp = new ApiReturnOfIsTwoNumberStructure();
        String value = "";
        SecondaryNumRecordEntity po = new SecondaryNumRecordEntity();
        String decPh = "";
        decPh = aesDecService.aesDec(phWrapper.param); 
        rsp = isTwoNumberCustomizeService.isTwoNumber(decPh); 
        if ((Buildins.function().equals(rsp.resultCode, "00000"))) {
            value = rsp.rspdata.servResult.row.attrList.value; 
            if (((Buildins.function().equals(value, "3")) || (Buildins.function().equals(value, "4")))) {
                po = getSecondaryNumCustomizeService.getSecondaryNum(phWrapper.param); 
                if (Buildins.function().hasValue(po)) {
                } else {
                    userid = getUserIdByPhCustomizeService.getUserIdByPh(phWrapper.param); 
                    if (Buildins.function().hasValue(userid)) {
                        deleteUserDataCustomizeService.deleteUserData();
                    } else {
                    } 

                    secondaryNumRecordEntityService.create(Buildins.function().newWithInitiation(new SecondaryNumRecordEntity(), _bean1 -> {
    _bean1.num = phWrapper.param; 
} ));
                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
