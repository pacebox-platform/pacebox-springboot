package tech.mhuang.pacebox.springboot.core.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.exception.ExceptionUtil;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;
import tech.mhuang.pacebox.springboot.protocol.Result;

import java.io.IOException;


/**
 * 通用异常拦截
 *
 * @author mhuang
 * @since 1.0.0
 */
public class CommonExceptionHandler implements HandlerExceptionResolver {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Value("${pacebox.springboot.exception.debug:false}")
    private Boolean debug;

    @Value("${system.error.message:服务器异常,请联系管理员}")
    private String systemErrorMessage;

    @Value("${not.support.error.message:不支持的请求方式}")
    private String notSupportedMessage;

    @Override
    public @Nullable ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, @Nullable Object handler, Exception ex) {
        // 设置响应类型为JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        Result result = new Result<>();
        int code = Result.SYS_FAILD;
        String message, field = null;
        switch (ex) {
            case BusinessException business -> {
                code = business.getCode();
                message = business.getMessage();
            }
            case BindException bindException -> {
                ObjectError error = bindException.getAllErrors().getFirst();
                if (error instanceof FieldError violationFieldError) {
                    field = violationFieldError.getField();
                } else {
                    field = error.getCode();
                }

                message = error.getDefaultMessage();
            }
            case HttpRequestMethodNotSupportedException ignored -> message = notSupportedMessage + request.getMethod();
            default -> message = systemErrorMessage;
        }
        result.setField(field);
        result.setCode(code);
        result.setMessage(message);
        if (debug) {
            logger.error("错误的信息是:{}",message,ex);
            result.setExceptionMsg(ExceptionUtil.getMessage(ex));
        }
        try {
            // 将结果对象转换为JSON写入响应
            response.getWriter().write(JsonUtil.toString(result));
        } catch (IOException e) {
            logger.error("异常处理输出失败", e);
        }

        // 返回空的ModelAndView表示已处理
        return new ModelAndView();
    }
}
