package recipe.usecases;

import javax.annotation.Generated;
import javax.annotation.ManagedBean;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.annotation.security.DeclareRoles;
import javax.annotation.security.DenyAll;
import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.annotation.security.RunAs;
import javax.annotation.sql.DataSourceDefinition;
import javax.annotation.sql.DataSourceDefinitions;
import javax.enterprise.event.Observes;

@Generated("MyCodeGenerator")
@ManagedBean(value = "myManagedBean")
@DeclareRoles({"admin", "user"})
@RunAs("admin")
@DataSourceDefinition(
        name = "java:app/jdbc/myDataSource",
        className = "org.h2.jdbcx.JdbcDataSource",
        url = "jdbc:h2:mem:test",
        user = "sa",
        password = "password"
    )
@DataSourceDefinitions({
    @DataSourceDefinition(
        name = "java:app/jdbc/ds1",
        className = "org.h2.jdbcx.JdbcDataSource",
        url = "jdbc:h2:mem:test1",
        user = "sa",
        password = "password1"
    ),
    @DataSourceDefinition(
        name = "java:app/jdbc/ds2",
        className = "org.h2.jdbcx.JdbcDataSource",
        url = "jdbc:h2:mem:test2",
        user = "sa",
        password = "password2"
    )
})
public class AnnotationDemo {

    @Nonnull
    private String name;

    @Nullable
    private String description;

    @PostConstruct
    public void init() {
        System.out.println("Initializing...");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Destroying...");
    }

    public void processWithPriority(@Observes MyEvent event) {
        System.out.println("Processing with priority...");
    }

    @Resource(name = "myResource")
    private MyResource myResource;

    @Resource(name = "resource1")
    private MyResource resource1;

    @Resource(name = "resource2")
    private MyResource resource2;

    @DenyAll
    public void denyAccess() {
        System.out.println("Access denied...");
    }

    @PermitAll
    public void grantAccess() {
        System.out.println("Access granted...");
    }

    @RolesAllowed({"admin"})
    public void adminAccess() {
        System.out.println("Admin access granted...");
    }

    public void runAsAdmin() {
        System.out.println("Running as admin...");
    }

    public void defineDataSource() {
        System.out.println("Data source defined...");
    }

    public void defineDataSources() {
        System.out.println("Data sources defined...");
    }
}