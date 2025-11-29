package com.example.springBucks.entity.po;

public class DemoBeanAuto {

    private DemoThreeBean demoThreeBean;

    public void setDemoThreeBean(DemoThreeBean demoThreeBean) {
        this.demoThreeBean = demoThreeBean;
    }

    @Override
    public String toString() {
        return "DemoBeanAuto{" +
                "demoThreeBean=" + demoThreeBean +
                '}';
    }
}
