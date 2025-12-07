package guru.qa.niffler.jupiter.extension;

import guru.qa.niffler.jupiter.annotation.UserType;
import guru.qa.niffler.model.StaticUser;
import org.apache.commons.lang3.time.StopWatch;
import org.junit.jupiter.api.extension.*;
import org.junit.platform.commons.support.AnnotationSupport;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

public class UsersQueueExtension implements BeforeEachCallback, ParameterResolver, AfterEachCallback {

    public static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(UsersQueueExtension.class);
    public static final Queue<StaticUser> EMPTY_USERS = new ConcurrentLinkedQueue<>();
    public static final Queue<StaticUser> WITH_FRIEND_USERS = new ConcurrentLinkedQueue<>();
    public static final Queue<StaticUser> WITH_INCOME_REQUEST_USERS = new ConcurrentLinkedQueue<>();
    public static final Queue<StaticUser> WITH_OUTCOME_REQUEST_USERS = new ConcurrentLinkedQueue<>();

    static {
        EMPTY_USERS.add(new StaticUser("olika", "olika", null, null, null));
        WITH_FRIEND_USERS.add(new StaticUser("barni", "Pl12", List.of("1234", "123456"), null, null));
        WITH_INCOME_REQUEST_USERS.add(new StaticUser("wizard", "ao10ao", null, List.of("olika"), null));
        WITH_OUTCOME_REQUEST_USERS.add(new StaticUser("hello", "qa12", null, null, List.of("1234", "ola")));
    }

    @SuppressWarnings("unchecked")
    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        Arrays.stream(context.getRequiredTestMethod().getParameters())
                .filter(p -> AnnotationSupport.isAnnotated(p, UserType.class))
                .map(p -> p.getAnnotation(UserType.class))
                .forEach(
                        ut -> {
                            Optional<StaticUser> user = Optional.empty();
                            StopWatch sw = StopWatch.createStarted();
                            while(user.isEmpty() && sw.getTime(TimeUnit.SECONDS) < 30) {
                               user = Optional.ofNullable(
                                   switch (ut.value()) {
                                    case EMPTY -> EMPTY_USERS.poll();
                                    case WITH_FRIENDS -> WITH_FRIEND_USERS.poll();
                                    case WITH_INCOME_REQUEST -> WITH_INCOME_REQUEST_USERS.poll();
                                    case WITH_OUTCOME_REQUEST -> WITH_OUTCOME_REQUEST_USERS.poll();
                               });
                            }
                            user.ifPresent(
                                    u -> {
                                        Map<UserType, StaticUser> userMap = (Map<UserType, StaticUser>) context.getStore(NAMESPACE)
                                                .getOrComputeIfAbsent(
                                                context.getUniqueId(),
                                                key -> new HashMap<UserType, StaticUser>(),
                                                Map.class
                                        );
                                        userMap.put(ut, u);
                                    }
                            );
                        }
                );
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return parameterContext.getParameter().getType().isAssignableFrom(StaticUser.class)
                && AnnotationSupport.isAnnotated(parameterContext.getParameter(), UserType.class);
    }

    @SuppressWarnings("unchecked")
    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        Map<UserType, StaticUser> userMap = extensionContext.getStore(NAMESPACE).get(extensionContext.getUniqueId(), Map.class);
        return userMap.get(parameterContext.getParameter().getAnnotation(UserType.class));
    }

    @SuppressWarnings("unchecked")
    @Override
    public void afterEach(ExtensionContext context) throws Exception {
        Map<UserType, StaticUser> userMap =  context.getStore(NAMESPACE).get(context.getUniqueId(), Map.class);
        for(Map.Entry<UserType, StaticUser> e : userMap.entrySet()) {
            UserType.Type userType = e.getKey().value();
            switch (userType) {
                case EMPTY -> EMPTY_USERS.add(e.getValue());
                case WITH_FRIENDS -> WITH_FRIEND_USERS.add(e.getValue());
                case WITH_INCOME_REQUEST -> WITH_INCOME_REQUEST_USERS.add(e.getValue());
                case WITH_OUTCOME_REQUEST -> WITH_OUTCOME_REQUEST_USERS.add(e.getValue());
            }
        }
    }
}