package com.defaulttenant.soundbridges.web.controller.logics.dto; 

import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 

public class LCAPCreateDepartmentCustomizeControllerDto {

    public LCAPDepartment department;

    public LCAPDepartment getDepartment() {
        return department;
    } 

    public void setDepartment(LCAPDepartment department) {
        this.department = department; 
    } 

}
