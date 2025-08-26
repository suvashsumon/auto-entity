package annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface UserInput {
    String prompt();
    boolean required() default true;
    String regex() default "";
}
