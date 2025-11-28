package com.rebelfoods.eatsure.pojo.surepoints;

import java.util.List;

public class CustomisationGroup {
    private String name;
    private List<Customisation> customisations;
    private int group_id;
    private String type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Customisation> getCustomisations() {
        return customisations;
    }

    public void setCustomisations(List<Customisation> customisations) {
        this.customisations = customisations;
    }

    public int getGroup_id() {
        return group_id;
    }

    public void setGroup_id(int group_id) {
        this.group_id = group_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
