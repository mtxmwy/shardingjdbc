package com.mt.demo.lombok;

/**
 * @Description TODO
 */
public class LombokTest {

    public static void main(String[] args) {
        LombokDemo demo = new LombokDemo();
        demo.setId(1);

        LombokDemo demo2 = new LombokDemo();
        demo2.setId(1);
        demo2.setShap("2");

        System.out.println(""+demo.equals(demo2));
    }
}
