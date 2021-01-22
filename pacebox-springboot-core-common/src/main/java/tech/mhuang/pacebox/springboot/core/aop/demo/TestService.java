package tech.mhuang.pacebox.springboot.core.aop.demo;

import org.springframework.context.annotation.Bean;

/**
 * @author yuanhang.huang
 * @version 1.0.0
 * @date 2021/1/18 17:52
 */
public class TestService {

    public void test() {
        System.out.println("=================test==================");
    }

    public void test1() {
        System.out.println("=================test1==================");
    }

    public void test2(String world) {
        System.out.println("================="+world+"==================");
    }

}
