package tech.mhuang.pacebox.springboot.autoconfiguration.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import io.swagger.v3.oas.models.tags.Tag;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import tech.mhuang.pacebox.core.util.StringUtil;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public class TagJavaDocOpenApiCustomizer implements GlobalOpenApiCustomizer {
    private final Predicate<String> snakeNameMatcher = Pattern.compile("^[a-zA-Z0-9-]+$").asPredicate();

    @Override
    public void customise(OpenAPI openApi) {
        List<Tag> tagsList = openApi.getTags();
        if (tagsList == null) {
            return;
        }
        for (Tag tag : tagsList) {
            if (snakeNameMatcher.test(tag.getName()) && StringUtil.isNotEmpty(tag.getDescription())) {
                String newName = tag.getDescription();
                // 同步修改映射关系
                for (Map.Entry<String, PathItem> entry : openApi.getPaths().entrySet()) {
                    String ignore = entry.getKey();
                    PathItem pathItem = entry.getValue();
                    List<Operation> operations = List.copyOf(pathItem.readOperations());
                    for (Operation operation : operations) {
                        for (int i = 0; i < operation.getTags().size(); i++) {
                            if (operation.getTags().get(i).equals(tag.getName())) {
                                operation.addParametersItem(new HeaderParameter().name("Authorization").description("jwt，请求前带Bearer"));
                                operation.getTags().set(i, newName);
                            }
                        }
                    }
                }
                tag.name(newName);
            }
        }
    }

}
