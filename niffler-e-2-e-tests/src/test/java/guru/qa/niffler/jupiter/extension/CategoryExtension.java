package guru.qa.niffler.jupiter.extension;

import guru.qa.niffler.api.SpendApiClient;
import guru.qa.niffler.jupiter.annotation.Category;
import guru.qa.niffler.jupiter.annotation.User;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.utils.RandomDataUtils;
import org.junit.jupiter.api.extension.*;
import org.junit.platform.commons.support.AnnotationSupport;

import java.util.UUID;

public class CategoryExtension implements BeforeEachCallback, AfterTestExecutionCallback, ParameterResolver {

    public static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(CategoryExtension.class);

    private final SpendApiClient spendApiClient = new SpendApiClient();

    @Override
    public void beforeEach(ExtensionContext context) {
        AnnotationSupport.findAnnotation(context.getRequiredTestMethod(), User.class)
                .ifPresent(userAnno -> {
                    if (userAnno.categories().length < 1) {
                        throw new RuntimeException("Category annotation must have at least one category");
                    }
                    Category categoryFromAnno = userAnno.categories()[0];  // берем первую категорию из массива - остальные игнорируем
                    CategoryJson category = new CategoryJson(UUID.randomUUID(), RandomDataUtils.randomCategoryName(), userAnno.username(), categoryFromAnno.archive());
                    context.getStore(NAMESPACE).put(
                            context.getUniqueId(),
                            spendApiClient.addCategory(category)
                    );
                });
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return parameterContext.getParameter().getType().isAssignableFrom(CategoryJson.class);

    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return extensionContext.getStore(NAMESPACE).get(extensionContext.getUniqueId(), CategoryJson.class);
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        CategoryJson storedCategory =
                context.getStore(CategoryExtension.NAMESPACE).get(context.getUniqueId(), CategoryJson.class);

        if (!storedCategory.archived()) {
            CategoryJson archivedCategory = new CategoryJson(
                    storedCategory.id(),
                    storedCategory.name(),
                    storedCategory.username(),
                    true
            );
            spendApiClient.updateCategory(archivedCategory);
        }
    }
}
