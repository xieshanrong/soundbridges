package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.DeleteUserModelByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DeleteUserModelByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DeleteUserModelByUserIdCustomizeServiceMapper deleteUserModelByUserIdCustomizeServiceMapper;

    @Autowired
    private DeleteUserModelRequestCustomizeService deleteUserModelRequestCustomizeService;

    public void deleteUserModelByUserId(String modelIl) {
        String userid = "";
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> userList = new ArrayList<>();
        AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C head = new AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        if (Buildins.function().hasValue(userid)) {
            userList = deleteUserModelByUserIdCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userid); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                head = Buildins.function().get(userList, 0L); 
                deleteUserModelRequestCustomizeService.deleteUserModelRequest(head.lCAPUser.phone, modelIl);
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
