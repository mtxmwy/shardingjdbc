package com.mt.demo.functionInterface;

import java.util.function.Function;

/**
 * @Description TODO
 */
public class test {

    public static void main(String[] args) {

        test t = new test();
        t.call(new IMyInterface() {
            @Override
            public void say() {
                System.out.println("hello");
            }
        });

        t.call(new InomarInterface() {
            @Override
            public void say() {
                System.out.println("world");
            }
        });

        InomarInterface inomarInterface = new InomarInterface() {
            @Override
            public void say() {
                System.out.println("cc");
            }
        };
        inomarInterface.say();

        InomarInterface inomarInterface1 = ()->{
            System.out.println("jj");
        };
        inomarInterface1.say();
    }

    public void call(IMyInterface iMyInterface){
        iMyInterface.say();
    }

    public void call(InomarInterface inomarInterface){
        inomarInterface.say();
    }


}
