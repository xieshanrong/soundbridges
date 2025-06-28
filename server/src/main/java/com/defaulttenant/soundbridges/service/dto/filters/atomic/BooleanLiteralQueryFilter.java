package com.defaulttenant.soundbridges.service.dto.filters.atomic;

import com.defaulttenant.soundbridges.config.Constants;
import com.defaulttenant.soundbridges.domain.enumeration.ErrorCodeEnum;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;

/**
 * @Author: sys
 */
public class BooleanLiteralQueryFilter extends AbstractQueryFilter {

    private Boolean value;

    public BooleanLiteralQueryFilter() {
        this.concept = "BooleanLiteral";
    }

    public BooleanLiteralQueryFilter(Boolean value) {
        this();
        this.value = value;
    }

    public Boolean getValue() {
        return value;
    }

    public void setValue(Boolean value) {
        this.value = value;
    }

    @Override
    public String sql(String dbType) {
        return QUESTION_MARK;
    }
}
