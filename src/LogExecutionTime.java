import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Where can this annotation be used? On methods
@Target(ElementType.METHOD)
// How long it stays in the code? Available at runtime
@Retention(RetentionPolicy.RUNTIME)
public @interface LogExecutionTime {

}
