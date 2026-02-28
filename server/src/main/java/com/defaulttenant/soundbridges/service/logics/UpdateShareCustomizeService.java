package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.DisconnectEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ShareReqStructure; 
import com.defaulttenant.soundbridges.repository.UpdateShareCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QrCodeShareEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateShareCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UpdateShareCustomizeServiceMapper updateShareCustomizeServiceMapper;

    @Autowired
    private QrCodeShareEntityService qrCodeShareEntityService;

    public void updateShare(ShareReqStructure vo) {
        List<QrCodeShareEntity> list = new ArrayList<>();
        QrCodeShareEntity head = new QrCodeShareEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新分享状态入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).toString()));
        if (Buildins.function().hasValue(vo.sessionId)) {
            list = Buildins.function().listTransform(updateShareCustomizeServiceMapper.getAnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E(vo), (item) -> item.qrCodeShare); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().get(list, 0L); 
{
                    String _it0 = vo.type;
                    if (Buildins.function().equals(_it0, "0")) {
                        head.isShare = ShareEnumEnum.FIELD_0; 
                        qrCodeShareEntityService.update(head, Arrays.asList("id", "updatedTime", "isShare"));
                    } else if (Buildins.function().equals(_it0, "1")) {
                        head.isDisconnect = DisconnectEnumEnum.FIELD_0; 
                        qrCodeShareEntityService.update(head, Arrays.asList("id", "updatedTime", "isDisconnect"));
                    } else {
                    } 

                } 
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
