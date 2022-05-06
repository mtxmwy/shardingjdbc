package com.mt.demo;

public class innerImpl implements InnerInterface, InnerInterface.Inner {
    @Override
    public void hello() {
        System.out.println("hello");
    }

    public static void main(String[] args) {
        innerImpl inner = new innerImpl();
        inner.hello();
    }

    @Override
    public void yy() {

    }

    class ss implements Inner{

        @Override
        public void yy() {

        }
    }
}
