package recipe.usecases;

import javax.annotation.Priority;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

@Priority(Interceptor.Priority.APPLICATION)
@Interceptor
public class MyInterceptor {

    @AroundInvoke
    public Object intercept(InvocationContext ctx) throws Exception {
        // Interceptor logic here
        System.out.println("Intercepting method: " + ctx.getMethod().getName());
        return ctx.proceed();
    }
}
