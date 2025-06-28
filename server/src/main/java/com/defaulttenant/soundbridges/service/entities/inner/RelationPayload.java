package com.defaulttenant.soundbridges.service.entities.inner;

import com.defaulttenant.soundbridges.repository.ReferenceHandleMapper;

public class RelationPayload {
    private String beRefProperty;
    private Class<? extends ReferenceHandleMapper> refEntityMapperClass;
    private String refProperty;
    private String delRule;

    public RelationPayload(String beRefProperty, Class<? extends ReferenceHandleMapper> refEntityMapperClass, String refProperty, String delRule) {
        this.beRefProperty = beRefProperty;
        this.refEntityMapperClass = refEntityMapperClass;
        this.refProperty = refProperty;
        this.delRule = delRule;
    }

    public String getBeRefProperty() {
        return beRefProperty;
    }

    public Class<? extends ReferenceHandleMapper> getRefEntityMapperClass() {
        return refEntityMapperClass;
    }

    public String getRefProperty() {
        return refProperty;
    }

    public String getDelRule() {
        return delRule;
    }


}
