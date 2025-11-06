package tech.mhuang.pacebox.springboot.core.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import tech.mhuang.pacebox.core.util.StringUtil;

/**
 * 长度检查方法
 *
 * @author mhuang
 * @since 1.0.0
 */

public class LengthCaseValidator implements ConstraintValidator<LengthCase, String> {

    /**
     * 长度
     */
    private int length;

    /**
     * 留空
     */
    public LengthCaseValidator() {
        super();
    }

    @Override
    public void initialize(LengthCase constraintAnnotation) {
        length = constraintAnnotation.length();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return length == StringUtil.length(value);
    }
}