package tech.mhuang.pacebox.springboot.core.aop.demo;

import org.aopalliance.aop.Advice;
import tech.mhuang.pacebox.springboot.core.aop.AopProxyFactoryBean;
import tech.mhuang.pacebox.springboot.core.aop.config.AopConfig;
import tech.mhuang.pacebox.springboot.core.aop.config.AopConfigParser;

import java.io.IOException;
import java.util.List;

/**
 * demo
 *
 * @author yuanhang.huang
 * @version 1.0.0
 * @date 2021/1/15 17:02
 */
public class test {

    public static void main(String[] args) throws IOException, ClassNotFoundException, IllegalAccessException, InstantiationException {

        String configPath = System.getProperty("user.dir") + "/pacebox-springboot-core-common/src/main/resources/aop.properties";
        AopConfigParser aopConfigParser = new AopConfigParser(configPath);

        List<AopConfig> aopConfigList = aopConfigParser.getConfigList();
        String expression = aopConfigList.get(0).getExpression();
        Advice advice = (Advice)Class.forName(aopConfigList.get(0).getAdvice()).newInstance();
        TestService test = new TestService();

        AopProxyFactoryBean aopProxyFactoryBean = new AopProxyFactoryBean();
        TestService proxy = aopProxyFactoryBean.getProxy(test, advice, expression);
        proxy.test2("test");


    }

}
