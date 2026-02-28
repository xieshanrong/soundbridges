package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.DisconnectEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ExpiredEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareEnumEnum; 
import com.defaulttenant.soundbridges.repository.GetUpdateQrCodeShareCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QrCodeShareEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUpdateQrCodeShareCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUpdateQrCodeShareCustomizeServiceMapper getUpdateQrCodeShareCustomizeServiceMapper;

    @Autowired
    private QrCodeShareEntityService qrCodeShareEntityService;

    public void getUpdateQrCodeShare(String uuid, String sessionId, String updateType) {
        List<QrCodeShareEntity> list = new ArrayList<>();
        QrCodeShareEntity head = new QrCodeShareEntity();
        QrCodeShareEntity updateQrCodeShare = new QrCodeShareEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUpdateQrCodeShare入参uuid：")).append(Buildins.function().toString(uuid)).append(Buildins.function().toString("，sessionId：")).append(Buildins.function().toString(sessionId)).append(Buildins.function().toString("，updateType：")).append(Buildins.function().toString(updateType)).toString()));
        list = Buildins.function().listTransform(getUpdateQrCodeShareCustomizeServiceMapper.getAnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E(sessionId, uuid), (item) -> item.qrCodeShare); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            head = Buildins.function().get(list, 0L); 
{
                String _it0 = updateType;
                if (Buildins.function().equals(_it0, "0")) {
                    head.isShare = ShareEnumEnum.FIELD_1; 
                    updateQrCodeShare = qrCodeShareEntityService.update(head, Arrays.asList("id", "isShare")); 
                } else if (Buildins.function().equals(_it0, "1")) {
                    head.isEexpired = ExpiredEnumEnum.FIELD_0; 
                    if ((Buildins.function().equals(head.isShare, ShareEnumEnum.FIELD_1))) {
                        updateQrCodeShare = qrCodeShareEntityService.update(head, Arrays.asList("id", "isEexpired")); 
                    } else {
                        head.isDisconnect = DisconnectEnumEnum.FIELD_0; 
                        updateQrCodeShare = qrCodeShareEntityService.update(head, Arrays.asList("id", "isEexpired", "isDisconnect")); 
                    } 

                } else if (Buildins.function().equals(_it0, "2")) {
                    head.isDisconnect = DisconnectEnumEnum.FIELD_0; 
                    updateQrCodeShare = qrCodeShareEntityService.update(head, Arrays.asList("id", "isDisconnect")); 
                } else {
                } 

            } 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUpdateQrCodeShare回参：")).append(Buildins.function().toString(updateQrCodeShare)).toString()));
        return ;
    } 

}
