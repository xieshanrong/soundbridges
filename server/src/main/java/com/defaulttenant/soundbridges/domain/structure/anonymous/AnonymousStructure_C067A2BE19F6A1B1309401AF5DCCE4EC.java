package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C067A2BE19F6A1B1309401AF5DCCE4EC {

    public AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0 soundMaterialConfig;

    public AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0 getSoundMaterialConfig() {
        return soundMaterialConfig;
    } 

    public void setSoundMaterialConfig(AnonymousStructure_DD54CC90DEC36075580F1645F71B1EC0 soundMaterialConfig) {
        this.soundMaterialConfig = soundMaterialConfig; 
    } 

}
