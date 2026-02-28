package com.defaulttenant.soundbridges.web.validation;

/**
 * @author sys
 */
public class ValidationRule {

    private String value;

    private String targetName;

    private String targetFunction;

    private String argvs;

    private String errorMsg;

    public String getArgvs() {
        return argvs;
    }

    public void setArgvs(String argvs) {
        this.argvs = argvs;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getTargetFunction() {
        return targetFunction;
    }

    public void setTargetFunction(String targetFunction) {
        this.targetFunction = targetFunction;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
