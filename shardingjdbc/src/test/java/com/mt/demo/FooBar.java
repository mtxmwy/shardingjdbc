package com.mt.demo;

import java.util.concurrent.Semaphore;

public class FooBar {

    private int n;

    private Semaphore  fooSeam = new Semaphore(1);
    private Semaphore  barSeam = new Semaphore(0);

    public FooBar(int n){
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            fooSeam.acquire();
            printFoo.run();
            barSeam.release();
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            barSeam.acquire();
            printBar.run();
            fooSeam.release();
        }
    }
}
