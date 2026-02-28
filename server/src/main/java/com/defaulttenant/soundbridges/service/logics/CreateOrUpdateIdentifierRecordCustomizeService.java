package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NewCallIdentifierEntity; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.CreateOrUpdateIdentifierRecordCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.NewCallIdentifierEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateIdentifierRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private CreateOrUpdateIdentifierRecordCustomizeServiceMapper createOrUpdateIdentifierRecordCustomizeServiceMapper;

    @Autowired
    private NewCallIdentifierEntityService newCallIdentifierEntityService;

    public void createOrUpdateIdentifierRecord(NewCallReqStructure req) {
        List<NewCallIdentifierEntity> sel = new ArrayList<>();
        NewCallIdentifierEntity body = new NewCallIdentifierEntity();
        List<NewCallIdentifierEntity> add = new ArrayList<>();
        NewCallIdentifierEntity addBody = new NewCallIdentifierEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("记录通话：")).append(Buildins.function().toString(JacksonUtils.toJson(req))).toString()));
        req.phone = aesEncService.aesEnc(req.phone); 
        req.otherPh = aesEncService.aesEnc(req.otherPh); 
        if (Buildins.function().hasValue(req.callIdentifier)) {
            sel = Buildins.function().listTransform(createOrUpdateIdentifierRecordCustomizeServiceMapper.getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD5(req), (item) -> item.newCallIdentifier); 
            if ((Buildins.function().length(sel).compareTo(0L) > 0)) {
                body = Buildins.function().listHead(sel); 
            } else {
            } 

{
                String _it0 = req.type;
                if (Buildins.function().equals(_it0, "add")) {
                    add = Buildins.function().listTransform(createOrUpdateIdentifierRecordCustomizeServiceMapper.getAnonymousStructure_8BB8BE377B001F83F8E0A49D78BDABD51(req), (item) -> item.newCallIdentifier); 
                    if ((Buildins.function().length(add).compareTo(0L) > 0)) {
                        addBody = Buildins.function().listHead(add); 
                    } else {
                    } 

                    addBody.callIdentifier = req.callIdentifier; 
                    addBody.otherPh = req.otherPh; 
                    addBody.party = req.party; 
                    addBody.ph = req.phone; 

                    newCallIdentifierEntityService.createOrUpdate(addBody, null);
                } else if (Buildins.function().equals(_it0, "update")) {
                    if (Buildins.function().hasValue(req.audioStreamUrl)) {
                        body.audioAtreamUrl = req.audioStreamUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.translateId)) {
                        body.translateId = req.translateId; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.otherTranslateId)) {
                        body.otherTranslateId = req.otherTranslateId; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.videoApplicationStreamUrl)) {
                        body.videoAppStreamUrl = req.videoApplicationStreamUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.audioApplicationStreamUrl)) {
                        body.audioAppStreamUrl = req.audioApplicationStreamUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.otherVideoApplicationStreamUrl)) {
                        body.otherVideoAppStreamUrl = req.otherVideoApplicationStreamUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.otherAudioApplicationStreamUrl)) {
                        body.otherAudioAppStreamUrl = req.otherAudioApplicationStreamUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.otherControlApplicationUrl)) {
                        body.otherControlApplicationUrl = req.otherControlApplicationUrl; 
                    } else {
                    } 

                    if (Buildins.function().hasValue(req.controlApplicationUrl)) {
                        body.controlApplicationUrl = req.controlApplicationUrl; 
                    } else {
                    } 

                    newCallIdentifierEntityService.createOrUpdate(body, null);
                } else if (Buildins.function().equals(_it0, "del")) {
                    if (Buildins.function().hasValue(body.id)) {
                        newCallIdentifierEntityService.delete(body.id);
                    } else {
                    } 

                } else {
                } 

            } 
        } else {
        } 

        return ;
    } 

}
