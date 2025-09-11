package tech.mhuang.pacebox.springboot.core.aop.config;


/**
 * aop config.
 *
 * @author yuanhang.huang
 * @since 1.0.0
 */

public class AopConfig {

    public String name;

    public String advice;

    public String expression;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }
}
