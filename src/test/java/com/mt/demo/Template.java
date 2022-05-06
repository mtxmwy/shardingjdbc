package com.mt.demo;

public final class Template {
    private void baseOperation(){
        System.out.println("do something");
    }

    public void templateMethod(ICallback callback){
        baseOperation();
        callback.cutomOperation();
    }
}
