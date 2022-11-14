package com.mt.demo;

/**
 * @Description TODO
 */
public enum Operator {

    ADD{
        @Override
        public int apply(int a, int b) {
            return a+b;
        }
    };

    public abstract int apply(int a,int b);
}
