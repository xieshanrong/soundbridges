package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.enumeration.ArticleTypeEnum; 

public class GetArticleListByTypeCustomizeControllerDto {

    public ArticleTypeEnum type;

    public ArticleTypeEnum getType() {
        return type;
    } 

    public void setType(ArticleTypeEnum type) {
        this.type = type; 
    } 

}
